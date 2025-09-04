package com.notesapp.notes_backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = NotesBackendApplication.class
)
@TestPropertySource(locations = "classpath:application-test.properties")
class NotesBackendApplicationTests {

    @Test
    void contextLoads() {
    }
}
