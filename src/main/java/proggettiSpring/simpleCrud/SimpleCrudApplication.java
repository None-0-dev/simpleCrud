package proggettiSpring.simpleCrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleCrudApplication {	

	public static void main(String[] args) {
		SpringApplication.run(SimpleCrudApplication.class, args);
		System.out.println("versione v1.1");
		System.out.println("App in Ascolto sulla Porta 8095");
	}
}