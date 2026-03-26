package com.example.demo.validator;

import com.example.demo.exception.BadRequestException;
import com.example.demo.model.Student;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {

    public void validate(List<Student> students) {
        for (Student student : students) {
            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("Reference étudiant obligatoire");
            }

            if (student.getFirstName() == null || student.getFirstName().isBlank()) {
                throw new BadRequestException("Prénom obligatoire");
            }

            if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("Nom obligatoire");
            }
        }
    }
}