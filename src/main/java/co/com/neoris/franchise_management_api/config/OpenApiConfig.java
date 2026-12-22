package co.com.neoris.franchise_management_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for OpenAPI documentation.
 * This class sets up the OpenAPI specification for the Franchise Management API.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Creates and configures the OpenAPI bean for the Franchise Management API.
     *
     * @return an OpenAPI instance with API information.
     */
    @Bean
    public OpenAPI franchiseManagementOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Franchise Management API")
                        .version("1.0.0")
                        .description("""
                                REST API for managing franchises,
                                branches, products, and inventory stock.

                                Features:
                                - Franchise creation and name updates.
                                - Branch creation and name updates.
                                - Product creation and deletion.
                                - Product name and stock updates.
                                - Maximum stock queries by franchise.

                                Built with Java 17 and Spring Boot 4.
                                """));
    }
}
