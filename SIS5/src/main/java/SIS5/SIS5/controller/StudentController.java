package SIS5.SIS5.controller;

import SIS5.SIS5.dto.request.StudentCreateDto;
import SIS5.SIS5.dto.response.StudentResponseDto;
import SIS5.SIS5.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        value = "/api/v1/students",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Tag(name = "Student API")
public class StudentController {

    private final StudentService studentService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Student created"),
            @ApiResponse(responseCode = "400", description = "Validation Error")
    })
    public StudentResponseDto createStudent(@Validated @RequestBody StudentCreateDto dto) {
        return studentService.createStudent(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student found"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    public StudentResponseDto getStudentById(@PathVariable String id) {
        return studentService.getStudentById(id);
    }

    @GetMapping
    @Operation(summary = "Get all students with pagination")
    @ApiResponse(responseCode = "200", description = "Success")
    public Page<StudentResponseDto> getAllStudents(Pageable pageable) {
        return studentService.getAllStudents(pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Student deleted"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public void deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
    }
}