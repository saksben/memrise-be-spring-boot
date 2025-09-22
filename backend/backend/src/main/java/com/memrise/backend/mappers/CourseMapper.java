package com.memrise.backend.mappers;

import com.memrise.backend.dto.CourseDto;
import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.LessonDto;
import com.memrise.backend.models.Course;
import com.memrise.backend.models.Language;
import com.memrise.backend.models.Lesson;
import com.memrise.backend.models.User;

import java.util.List;
import java.util.stream.Collectors;

public class CourseMapper {

    // From entity to Dto
    public static CourseDto toDto(Course course) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setSlug(course.getSlug());
        dto.setDescription(course.getDescription());

        dto.setAuthorId(course.getAuthor().getId());
        dto.setKnownLanguageId(course.getKnownLanguage().getId());
        dto.setLearnLanguageId(course.getLearnLanguage().getId());

        if (course.getLessons() != null) {
            dto.setLessons(
                course.getLessons().stream()
                    .map(CourseMapper::mapLesson)
                    .collect(Collectors.toList())
            );
        }
        return dto;
    }

    private static LessonDto mapLesson(Lesson lesson) {
        LessonDto dto = new LessonDto();
        dto.setId(lesson.getId());
        dto.setName(lesson.getName());
        dto.setCourseId(lesson.getCourse().getId());
        dto.setWords(
        lesson.getWords() != null
            ? lesson.getWords().stream().map(WordMapper::toDto).toList()
            : List.of()
);
        return dto;
    }

    // From Dto to entity
    public static Course fromCreateDto(CreateCourseDto dto, User author, Language knownLanguage, Language learnLanguage) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setSlug(dto.getSlug());
        course.setDescription(dto.getDescription());

        course.setAuthor(author);
        course.setKnownLanguage(knownLanguage);
        course.setLearnLanguage(learnLanguage);

        return course;
    }
}
