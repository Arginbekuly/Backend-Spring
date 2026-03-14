package SIS5.SIS5.config;


import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenConfig {

    @Bean
    public GroupedOpenApi teachersApi() {
        return GroupedOpenApi.builder()
                .group("Teachers")
                .pathsToMatch("/api/v1/teachers/**")
                .build();
    }

    @Bean
    public GroupedOpenApi coursesApi() {
        return GroupedOpenApi.builder()
                .group("Courses")
                .pathsToMatch("/api/v1/courses/**")
                .build();
    }

    @Bean
    public GroupedOpenApi studentsApi() {
        return GroupedOpenApi.builder()
                .group("Students")
                .pathsToMatch("/api/v1/students/**")
                .build();
    }

}