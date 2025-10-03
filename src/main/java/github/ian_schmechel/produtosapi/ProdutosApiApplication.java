package github.ian_schmechel.produtosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProdutosApiApplication {

    public String helloWorld(){
        return "Hello World";
    }

	static void main(String[] args) {
		SpringApplication.run(ProdutosApiApplication.class, args);
	}

}
