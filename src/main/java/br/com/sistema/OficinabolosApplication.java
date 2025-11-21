package br.com.sistema;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class OficinabolosApplication {

	public static void main(String[] args) {
		SpringApplication.run(OficinabolosApplication.class, args);
        System.out.println("Em execução - "+ LocalDateTime.now());
	}

}
