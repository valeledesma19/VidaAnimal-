package com.vidaanimal.vidaanimal_backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.jwt.secret=clave-solo-para-pruebas-automatizadas-0123456789")
class VidaanimalBackendApplicationTests {

	@Test
	void contextLoads() {
	}

}
