package co.com.neoris.franchise_management_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bootstraps the franchise management API using Spring Boot.
 */
@SpringBootApplication
public class FranchiseManagementApiApplication {

	/**
	 * Starts the application and its embedded web server.
	 *
	 * @param args command-line arguments passed to Spring Boot
	 * indent=
	 */
	public static void main(String[] args) {

		SpringApplication.run(FranchiseManagementApiApplication.class, args);
	}

}
