package com.examly.springapp;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ActiveProfiles("test")
@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
class SpringappAirQualityTests {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper om = new ObjectMapper();

    // -------------------- API Tests --------------------

    @Order(1)
    @Test
    void should_add_city_and_return_200() throws Exception {
        String cityData = """
            {
              "city": "Delhi",
              "aqi": 150.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.city").value("Delhi"))
            .andExpect(jsonPath("$.aqi").value(150.0));
    }

    @Order(2)
    @Test
    void should_allow_duplicate_city_and_return_200() throws Exception {
        String cityData = """
            {
              "city": "Delhi",
              "aqi": 160.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData))
            .andExpect(status().isOk());
    }

    @Order(3)
    @Test
    void should_return_all_cities_as_array() throws Exception {
        mockMvc.perform(get("/api/airquality/allCities")
                .with(jwt())
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Order(4)
    @Test
    void should_return_cities_by_name() throws Exception {
        mockMvc.perform(get("/api/airquality/byCity")
                .with(jwt())
                .param("cityName", "Delhi")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Order(5)
    @Test
    void should_return_empty_array_for_nonexistent_city() throws Exception {
        mockMvc.perform(get("/api/airquality/byCity")
                .with(jwt())
                .param("cityName", "NonexistentCity")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(0));
    }

    @Order(6)
    @Test
    void should_return_cities_sorted_by_date() throws Exception {
        mockMvc.perform(get("/api/airquality/sortedByDate")
                .with(jwt())
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Order(7)
    @Test
    void should_delete_city_successfully() throws Exception {
        // Create a city first
        String cityData = """
            {
              "city": "DeleteCity",
              "aqi": 80.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        String response = mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString(StandardCharsets.UTF_8);

        JsonNode node = om.readTree(response);
        long id = node.get("id").asLong();
        assertTrue(id > 0);

        // Delete the city
        mockMvc.perform(delete("/api/airquality/{id}", id).with(jwt()))
            .andExpect(status().isOk());
    }

    @Order(8)
    @Test
    void should_handle_multiple_cities_with_same_name() throws Exception {
        String cityData = """
            {
              "city": "Mumbai",
              "aqi": 95.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData))
            .andExpect(status().isOk());

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData))
            .andExpect(status().isOk());

        mockMvc.perform(get("/api/airquality/byCity")
                .with(jwt())
                .param("cityName", "Mumbai"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Order(9)
    @Test
    void should_allow_duplicate_city_with_different_aqi() throws Exception {
        String cityData1 = """
            {
              "city": "Chennai",
              "aqi": 120.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        String cityData2 = """
            {
              "city": "Chennai",
              "aqi": 135.0,
              "lastUpdated": "%s"
            }
        """.formatted(LocalDateTime.now());

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData1))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.aqi").value(120.0));

        mockMvc.perform(post("/api/airquality/addCity")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON)
                .content(cityData2))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.aqi").value(135.0));
    }

    

    // -------------------- Project Structure Tests --------------------

    @Test
    void controller_directory_should_exist() { assertDir("src/main/java/com/examly/springapp/controller"); }

    @Test
    void airquality_controller_file_should_exist() { assertFile("src/main/java/com/examly/springapp/controller/AirQualityController.java"); }

    @Test
    void model_directory_should_exist() { assertDir("src/main/java/com/examly/springapp/model"); }

    @Test
    void airquality_model_file_should_exist() { assertFile("src/main/java/com/examly/springapp/model/AirQuality.java"); }

    @Test
    void repository_directory_should_exist() { assertDir("src/main/java/com/examly/springapp/repository"); }

    @Test
    void airquality_repository_file_should_exist() { assertFile("src/main/java/com/examly/springapp/repository/AirQualityRepository.java"); }

    @Test
    void service_directory_should_exist() { assertDir("src/main/java/com/examly/springapp/service"); }

    @Test
    void airquality_service_interface_should_exist() { checkClassExists("com.examly.springapp.service.AirQualityService"); }

    @Test
    void airquality_service_impl_class_should_exist() { checkClassExists("com.examly.springapp.service.AirQualityServiceImpl"); }

    @Test
    void airquality_model_should_have_city_field() { checkFieldExists("com.examly.springapp.model.AirQuality", "city"); }

    @Test
    void airquality_model_should_have_aqi_field() { checkFieldExists("com.examly.springapp.model.AirQuality", "aqi"); }

    @Test
    void airquality_model_should_have_lastUpdated_field() { checkFieldExists("com.examly.springapp.model.AirQuality", "lastUpdated"); }

    // -------------------- Helpers --------------------

    private void assertDir(String path) {
        assertTrue(new java.io.File(path).exists(), "Missing directory: " + path);
    }

    private void assertFile(String path) {
        assertTrue(new java.io.File(path).exists(), "Missing file: " + path);
    }

    private void checkClassExists(String className) {
        try { Class.forName(className); }
        catch (ClassNotFoundException e) { fail("Class " + className + " does not exist."); }
    }

    private void checkFieldExists(String className, String fieldName) {
        try {
            Class<?> clazz = Class.forName(className);
            clazz.getDeclaredField(fieldName);
        } catch (ClassNotFoundException | NoSuchFieldException e) {
            fail("Field " + fieldName + " in class " + className + " does not exist.");
        }
    }
}
