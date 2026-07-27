package com.mycompany.task2;

import Categories.*;
import java.time.LocalDate;

public abstract class Person {

    private String nationalId;
    private String name;
    private Job job;
    private int birthYear;

    public Person() {
    }

    public Person(String nationalId, String name, Job job) {
        this.nationalId = nationalId;
        this.name = name;
        this.job = job;
        this.birthYear = extractBirthYear();
    }

    public Person(String nationalId, String name) {
        this.nationalId = nationalId;
        this.name = name;
        this.birthYear = extractBirthYear();
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
        this.birthYear = extractBirthYear();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public int getAge() {
        if (birthYear <= 0) return 0;
        return LocalDate.now().getYear() - birthYear;
    }

    private int extractBirthYear() {

        if (nationalId == null || nationalId.length() != 14
                || (nationalId.charAt(0) != '2' && nationalId.charAt(0) != '3')) {
            System.out.println("invalid national id");
            return 0;
        }

        try {
            int year = (nationalId.charAt(0) == '2') ? 1900 : 2000;
            year += Integer.parseInt(nationalId.substring(1, 3));
            return year;
        } catch (NumberFormatException e) {
            System.out.println("invalid national id");
            return 0;
        }
    }

    public String getCategory(int birthYear) {
        if (birthYear >= 1930 && birthYear <= 1950) {
            return "old1";
        } else if (birthYear >= 1960 && birthYear <= 1970) {
            return "old2";
        } else if (birthYear >= 1996 && birthYear < 2002) {
            return "young1";
        } else if (birthYear >= 2002) {
            return "young2";
        } else {
            return "invalid";
        }
    }
}