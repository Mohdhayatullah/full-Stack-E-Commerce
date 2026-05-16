package org.superSell.VMall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableTransactionManagement
@SpringBootApplication
public class RoleBasedAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoleBasedAuthApplication.class, args);
	}

}
