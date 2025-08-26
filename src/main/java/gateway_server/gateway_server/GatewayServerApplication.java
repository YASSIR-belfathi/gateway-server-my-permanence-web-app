package gateway_server.gateway_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class GatewayServerApplication {

	public static void main(String[] args) {
		Dotenv env = Dotenv.configure().directory("./gateway-server/").filename(".env").ignoreIfMissing().load();

		System.setProperty("KEYCLOAK_URL", env.get("KEYCLOAK_URL"));
		System.setProperty("FRONT_END_URL", env.get("FRONT_END_URL"));

		SpringApplication.run(GatewayServerApplication.class, args);
	}

}
