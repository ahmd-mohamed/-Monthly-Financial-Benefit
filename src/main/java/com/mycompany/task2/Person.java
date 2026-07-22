package com.mycompany.task2;

import Categories.*;

import java.time.LocalDate;

public abstract class Person implements Category {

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
        return LocalDate.now().getYear() - birthYear;
    }

    private int extractBirthYear() {
        int year = 0;

        if (nationalId.charAt(0) == '2') {
            year = 1900;
        } else if (nationalId.charAt(0) == '3') {
            year = 2000;
        }

        year += Integer.parseInt(nationalId.substring(1, 3));

        return year;
    }

    public String getCategory(int birthYear) {
        if(1930<=birthYear&&birthYear<1950) {
            return "old1";
        }
        else if(1960<=birthYear&&birthYear<1970) {
            return "old2";
        } else if (1996<=birthYear&&birthYear<2002) {
            return "young1";
        }
          else if (birthYear>=2002) {
              return "young2";
        }
          else {
              return "invalid";
        }
        }

    }


/*Category 1 – Old
Sub-Category 1
Birth Year: 1930 – 1950
 First Month → Receive the base monthly amount.
 Second Month → Apply 20% increase.
 Third Month → Apply 35% increase.
 From the Fourth Month onwards → Return to the base amount.
Sub-Category 2
Birth Year: 1960 – 1970
 First Month → Apply 20% increase.
 Remaining Months → Receive the base amount.
Category 2 – Young
Sub-Category 1
Birth Year: 1996 – 2002
 First Month → Apply 5% increase.
 This sub-category has its own predefined list of allowed jobs.
 If the person selects one of the allowed jobs, the configured business rules for this subcategory are applied.
 If the selected job is removed, the person returns to the normal calculation.
Sub-Category 2
2002-Yesterday
 This sub-category has a different predefined list of jobs from Sub-Category 1.
 The monthly financial amount is calculated based on the selected job.
 Each job has its own configured monthly amount.
 If the selected job is removed, the job-based amount is no longer applied. */