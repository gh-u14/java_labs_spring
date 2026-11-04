package ru.education.springmvc;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class TaskController {

    @GetMapping(
            value = "/about",
            produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8"
    )
    public String about() {
        return "Андрей, РИМ-250950";
    }

    @GetMapping(
            value = "/time",
            produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8"
    )
    public String time() {
        return OffsetDateTime.now().toString();
    }

    @GetMapping(
            value = "/uppercase",
            produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8"
    )
    public String uppercase(@RequestParam(name = "text") String text) {
        return text.toUpperCase();
    }
}
