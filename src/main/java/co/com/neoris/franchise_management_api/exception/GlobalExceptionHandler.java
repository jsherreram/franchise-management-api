package co.com.neoris.franchise_management_api.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Global exception handler for the franchise management API.
 * This class handles exceptions thrown by controllers and provides standardized error responses to clients.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles ResourceNotFoundException and returns a standardized error response. HTTP 404.
     *
     * @param ex      the ResourceNotFoundException thrown
     * @param request the HttpServletRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex,
                                                HttpServletRequest request) {

        return buildProblem(
                HttpStatus.NOT_FOUND,
                "Resource Not Found",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    /**
     * Handles MethodArgumentNotValidException and returns a standardized error response. HTTP 400.
     *
     * @param ex      the MethodArgumentNotValidException thrown
     * @param headers the HTTP headers
     * @param status  the HTTP status code
     * @param request the WebRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        List<Map<String, String>> errors = ex
                .getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error -> Map.of(
                                "field", error.getField(),
                                "message",
                                error.getDefaultMessage() == null
                                        ? "Invalid value"
                                        : error.getDefaultMessage()
                        ))
                        .toList();

        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problem.setTitle("Validation Failed");
        problem.setDetail("One or more request fields contain invalid values.");
        problem.setProperty("errors", errors);

        return ResponseEntity.badRequest().body(problem);
    }

    /**
     * Handles HandlerMethodValidationException and returns a standardized error response. HTTP 400.
     *
     * @param ex      the HandlerMethodValidationException thrown
     * @param headers the HTTP headers
     * @param status  the HTTP status code
     * @param request the WebRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @Override
    protected ResponseEntity<Object> handleHandlerMethodValidationException(HandlerMethodValidationException ex,
                                                                            HttpHeaders headers,
                                                                            HttpStatusCode status,
                                                                            WebRequest request) {

        if (ex.isForReturnValue()) {
            return super.handleHandlerMethodValidationException(ex, headers, status, request);
        }

        List<Map<String, String>> errors = new ArrayList<>();

        for (ParameterValidationResult result : ex.getParameterValidationResults()) {
            if (result instanceof ParameterErrors parameterErrors) {
                for (FieldError error : parameterErrors.getFieldErrors()) {
                    errors.add(Map.of(
                            "field", error.getField(),
                            "message", error.getDefaultMessage() == null
                                    ? "Invalid value"
                                    : error.getDefaultMessage()
                    ));
                }
            } else {
                String parameterName = result.getMethodParameter().getParameterName();

                for (MessageSourceResolvable error : result.getResolvableErrors()) {
                    errors.add(Map.of(
                            "field", parameterName == null
                                    ? "parameter"
                                    : parameterName,
                            "message", error.getDefaultMessage() == null
                                    ? "Invalid value"
                                    : error.getDefaultMessage()
                    ));
                }
            }
        }

        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problem.setTitle("Validation Failed");
        problem.setDetail("One or more request fields contain invalid values.");
        problem.setProperty("errors", errors);

        return ResponseEntity.badRequest().body(problem);
    }

    /**
     * Handles HttpMessageNotReadableException and returns a standardized error response. HTTP 400.
     *
     * @param ex      the HttpMessageNotReadableException thrown
     * @param headers the HTTP headers
     * @param status  the HTTP status code
     * @param request the WebRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problem.setTitle("Malformed Request");
        problem.setDetail("The request body is missing, malformed, or contains invalid data types.");

        return ResponseEntity.badRequest().body(problem);
    }

    /**
     * Handles HttpRequestMethodNotSupportedException and returns a standardized error response. HTTP 405.
     *
     * @param ex      the HttpRequestMethodNotSupportedException thrown
     * @param headers the HTTP headers
     * @param status  the HTTP status code
     * @param request the WebRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex,
                                                                         HttpHeaders headers,
                                                                         HttpStatusCode status,
                                                                         WebRequest request) {

        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.METHOD_NOT_ALLOWED);

        problem.setTitle("Method Not Allowed");
        problem.setDetail("The HTTP method is not supported for this endpoint.");

        return handleExceptionInternal(ex, problem, headers, status, request);
    }

    /**
     * Handles all other exceptions not explicitly handled by other methods and returns a standardized error response. HTTP 500.
     *
     * @param ex      the Exception thrown
     * @param request the HttpServletRequest that resulted in the exception
     * @return a ProblemDetail object containing error details
     */
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleInternalServerError(Exception ex,
                                                   HttpServletRequest request) {

        log.error("Unexpected error processing request", ex);

        return buildProblem(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "An unexpected error occurred while processing the request.",
                request.getRequestURI()
        );
    }

    /**
     * Builds a ProblemDetail object with the specified parameters.
     *
     * @param status the HTTP status code
     * @param title  the title of the problem
     * @param detail the detailed message of the problem
     * @param path   the request path that caused the problem
     * @return a ProblemDetail object containing error details
     */
    private ProblemDetail buildProblem(HttpStatus status,
                                       String title,
                                       String detail,
                                       String path) {

        ProblemDetail problem = ProblemDetail.forStatus(status);

        problem.setTitle(title);
        problem.setDetail(detail);
        problem.setInstance(URI.create(path));

        return problem;
    }

}
