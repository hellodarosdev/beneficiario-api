package br.com.ekan.beneficiario_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RestController
@RequestMapping("/")

public class BeneficiarioApiApplication {

    @GetMapping
    public String getHomeTeste() {
        return "Beneficiarios - API Home";}

	public static void main(String[] args) {

        SpringApplication.run(BeneficiarioApiApplication.class, args);
	}

}
