package ru.narseev.MySecondTestSpringBoot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class MySecondTestSpringBootApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void feedbackReturnsSuccessForValidRequest() throws Exception {
		mockMvc.perform(post("/feedback")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "uid": "12345",
								  "operationUid": "op-001",
								  "systemTime": "2026-09-26T09:10:00.000"
								}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.code").value("success"))
				.andExpect(jsonPath("$.uid").value("12345"))
				.andExpect(jsonPath("$.operationUid").value("op-001"));
	}

	@Test
	void feedbackReturnsBadRequestForMissingRequiredFields() throws Exception {
		mockMvc.perform(post("/feedback")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "uid": "",
								  "operationUid": "op-001"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("failed"))
				.andExpect(jsonPath("$.errorCode").value("ValidationException"));
	}

	@Test
	void feedbackReturnsBadRequestForTooLongUidFields() throws Exception {
		mockMvc.perform(post("/feedback")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "uid": "123456789012345678901234567890123",
								  "operationUid": "123456789012345678901234567890123",
								  "systemTime": "2026-09-26T09:10:00.000"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("failed"))
				.andExpect(jsonPath("$.errorCode").value("ValidationException"));
	}

	@Test
	void feedbackReturnsBadRequestForUnsupportedUid() throws Exception {
		mockMvc.perform(post("/feedback")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "uid": "123",
								  "operationUid": "op-001",
								  "systemTime": "2026-09-26T09:10:00.000"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.code").value("failed"))
				.andExpect(jsonPath("$.errorCode").value("UnsupportedCodeException"))
				.andExpect(jsonPath("$.errorMessage").value("Неподдерживаемый uid"));
	}

}
