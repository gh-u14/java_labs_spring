package ru.urfu.registry;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StudentComparisonController {

    private final StudentSqlQueries sql;
    private final StudentRepository students;

    StudentComparisonController(StudentSqlQueries sql, StudentRepository students) {
        this.sql = sql;
        this.students = students;
    }

    @GetMapping("/api/lab07/compare")
    Comparison compare(@RequestParam @NotBlank @Size(max = 40) String faculty) {
        return new Comparison(sql.findIdsByFaculty(faculty),
                students.findIdsByFacultyJpql(faculty),
                students.findByFacultyOrderById(faculty).stream().map(Student::getId).toList());
    }

    @GetMapping("/api/lab07/ids")
    List<Long> idsByFacultyAndMinAge(@RequestParam @NotBlank @Size(max = 40) String faculty,
            @RequestParam @Min(16) @Max(100) int minAge) {
        return students.findIdsByFacultyAndMinAge(faculty, minAge);
    }

    record Comparison(List<Long> jdbc, List<Long> jpql, List<Long> derived) {
    }
}
