package com.memrise.backend.config;

import com.memrise.backend.models.*;
import com.memrise.backend.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

// Seeds the db with initial data
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(LanguageRepository languageRepo,
                                   UserRepository userRepo,
                                   CourseRepository courseRepo,
                                   LessonRepository lessonRepo,
                                   WordRepository wordRepo) {
        return args -> {

            if (languageRepo.count() == 0) {
                
                Language english = new Language();
                english.setName("English (US)");
                english.setSlug("english-us");

                Language spanish = new Language();
                spanish.setName("Spanish (Mexico)");
                spanish.setSlug("spanish-mexico");

                Language french = new Language();
                french.setName("French");
                french.setSlug("french");

                Language chinese = new Language();
                chinese.setName("Chinese (Simplified)");
                chinese.setSlug("chinese-simplified");

                languageRepo.saveAll(Set.of(english, spanish, french, chinese));
                System.out.println("Seeded Languages");
            }

            if (userRepo.count() == 0) {
                User admin = new User();
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setUsername("admin");
                admin.setPassword("password"); // TODO: hash in prod
                userRepo.save(admin);

                User demo = new User();
                demo.setFirstName("Demo");
                demo.setLastName("User");
                demo.setUsername("demo");
                demo.setPassword("password");
                userRepo.save(demo);

                System.out.println("Seeded Users");
            }

            if (courseRepo.count() == 0) {
                Language french = languageRepo.findBySlug("french").get();
                Language english = languageRepo.findBySlug("english-us").get();
                User admin = userRepo.findByUsername("admin").get();

                Course french1 = new Course();
                french1.setName("French 1");
                french1.setSlug("french-1");
                french1.setDescription("Learn the fundamentals of French.");
                french1.setAuthor(admin);
                french1.setKnownLanguage(english);
                french1.setLearnLanguage(french);
                courseRepo.save(french1);

                Course french2 = new Course();
                french2.setName("French 2");
                french2.setSlug("french-2");
                french2.setDescription("Learn enough about French to get around France.");
                french2.setAuthor(admin);
                french2.setKnownLanguage(english);
                french2.setLearnLanguage(french);
                courseRepo.save(french2);

                Course french3 = new Course();
                french3.setName("French 3");
                french3.setSlug("french-3");
                french3.setDescription("Now that you know the basics of French, learn how make conversation in French.");
                french3.setAuthor(admin);
                french3.setKnownLanguage(english);
                french3.setLearnLanguage(french);
                courseRepo.save(french3);

                System.out.println("Seeded Courses");
            }

            if (lessonRepo.count() == 0) {
                Course frenchCourse = courseRepo.findBySlug("french-1").orElseThrow(() -> new RuntimeException("Missing course"));

                Lesson first = new Lesson();
                first.setName("Launchpad!");
                first.setLessonIndex(1);
                first.setCourse(frenchCourse);
                lessonRepo.save(first);

                Lesson second = new Lesson();
                second.setName("I Come in Peace");
                second.setLessonIndex(2);
                second.setCourse(frenchCourse);
                lessonRepo.save(second);

                Lesson third = new Lesson();
                third.setName("Being Human");
                third.setLessonIndex(3);
                third.setCourse(frenchCourse);
                lessonRepo.save(third);

                System.out.println("Seeded Lessons");
            }

            if (wordRepo.count() == 0) {
                Course french = courseRepo.findBySlug("french-1").orElseThrow(() -> new RuntimeException("Missing course"));

                Lesson first = lessonRepo.findByNameAndCourse("Launchpad!", french).get();
                Lesson second = lessonRepo.findByNameAndCourse("I Come in Peace", french).get();
                Lesson third = lessonRepo.findByNameAndCourse("Being Human", french).get();

                Word hi = new Word();
                hi.setName("salut");
                hi.setTranslation("hi");
                hi.setLesson(first);
                wordRepo.save(hi);

                Word whatsUp = new Word();
                whatsUp.setName("quoi de neuf ?");
                whatsUp.setTranslation("what's up?");
                whatsUp.setLesson(first);
                wordRepo.save(whatsUp);

                Word letsGo = new Word();
                letsGo.setName("allons-y !");
                letsGo.setTranslation("let's go!");
                letsGo.setLesson(first);
                wordRepo.save(letsGo);

                Word bottomsUp = new Word();
                bottomsUp.setName("santé !");
                bottomsUp.setTranslation("bottoms up!");
                bottomsUp.setLesson(first);
                wordRepo.save(bottomsUp);

                Word it = new Word();
                it.setName("ça");
                it.setTranslation("it; this; that");
                it.setLesson(second);
                wordRepo.save(it);

                Word how = new Word();
                how.setName("comment");
                how.setTranslation("how");
                how.setLesson(second);
                wordRepo.save(how);

                Word howAreYou = new Word();
                howAreYou.setName("comment ça va ?");
                howAreYou.setTranslation("how are you?");
                howAreYou.setLesson(second);
                wordRepo.save(howAreYou);

                Word very = new Word();
                very.setName("très");
                very.setTranslation("very");
                very.setLesson(second);
                wordRepo.save(very);

                Word happy = new Word();
                happy.setName("content");
                happy.setTranslation("happy");
                happy.setLesson(third);
                wordRepo.save(happy);

                Word sad = new Word();
                sad.setName("triste");
                sad.setTranslation("sad");
                sad.setLesson(third);
                wordRepo.save(sad);

                Word angry = new Word();
                angry.setName("en colère");
                angry.setTranslation("angry");
                angry.setLesson(third);
                wordRepo.save(angry);

                Word sick = new Word();
                sick.setName("malade");
                sick.setTranslation("sick");
                sick.setLesson(third);
                wordRepo.save(sick);

                System.out.println("Seeded Words");
            }

            System.out.println("Database seeding complete!");
        };
    }
}
