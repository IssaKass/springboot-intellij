package org.example.model;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Author: abdallah-issakass
 */
@Component
public class Student {
    private Long id;
    private String name;
    private LocalDate birthDate;
}
