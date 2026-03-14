package SIS6.SIS6.controller;

import SIS6.SIS6.dto.request.TeacherCreateDto;
import SIS6.SIS6.dto.response.TeacherResponseDto;
import SIS6.SIS6.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        value = "/api/v1/teachers",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Tag(name = "Teacher API")
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create teacher")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Teacher created"),
            @ApiResponse(responseCode = "400", description = "Validation Error")
    })
    public TeacherResponseDto createTeacher(@Validated @RequestBody TeacherCreateDto dto) {
        return teacherService.createTeacher(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get teacher by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Teacher found"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    public TeacherResponseDto getTeacherById(@PathVariable String id) {
        return teacherService.getTeacherById(id);
    }

    @GetMapping("/allTeachers")
    @Operation(summary = "Get all teachers")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<TeacherResponseDto> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete teacher")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Teacher deleted"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public void deleteTeacher(@PathVariable String id) {
        teacherService.deleteTeacher(id);
    }
}