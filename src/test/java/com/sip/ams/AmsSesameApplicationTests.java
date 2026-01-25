package com.sip.ams;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
		properties = {
				"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"
		}
)
class AmsSesameApplicationTests {

	@Test
	void contextLoads() {
		// passes if Spring context loads
	}
}
