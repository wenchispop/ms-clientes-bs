package cl.duoc.ms_clientes_bs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsClientesBsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsClientesBsApplication.class, args);
	}

}
