package SIS6.SIS6.controller;

import SIS6.SIS6.dto.request.CourseCreateDto;
import SIS6.SIS6.dto.response.CourseResponseDto;
import SIS6.SIS6.service.CourseService;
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
        value = "/api/v1/courses",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Tag(name = "Course API")
public class CourseController {

    private final CourseService courseService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new course")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Course successfully created"),
            @ApiResponse(responseCode = "400", description = "Validation Error")
    })
    public CourseResponseDto createCourse(@Validated @RequestBody CourseCreateDto dto) {
        return courseService.createCourse(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get course by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Course found"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    public CourseResponseDto getCourseById(@PathVariable String id) {
        return courseService.getCourseById(id);
    }

    @GetMapping("/allCourses")
    @Operation(summary = "Get all courses")
    @ApiResponse(responseCode = "200", description = "List of courses retrieved")
    public List<CourseResponseDto> getAllCourses() {
        return courseService.getAllCourses();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Update an existing course")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Course updated"),
            @ApiResponse(responseCode = "400", description = "Validation Error"),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public CourseResponseDto updateCourse(@PathVariable String id,
                                          @Validated @RequestBody CourseCreateDto dto) {
        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a course")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Course deleted"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public void deleteCourse(@PathVariable String id) {
        courseService.deleteCourse(id);
    }
}