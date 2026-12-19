package sn.supdeco.academy_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import sn.supdeco.academieapi.AcademieApiApplication;

@SpringBootTest(classes = AcademieApiApplication.class)
@ActiveProfiles("test")
class AcademyApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
