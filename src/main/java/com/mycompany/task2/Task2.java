
package com.mycompany.task2;


import Categories.Category;
import Categories.GeneralCategory;
import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Task2 {

    public static void main(String[] args) {

        OldPerson person1 = new OldPerson("30307231401272","Ahmed");
        System.out.println("birth year "+ person1.getBirthYear());


        System.out.println("age : "+person1.getAge());
        System.out.println("category " +person1.validation());
        System.out.println("benifit "+ person1.calculateBenefit(1500,2));


        Job job1 = new Job(
                "Software Engineer",
                "Develops and maintains software applications",
                12000
        );

        Job job2 = new Job(
                "Data Analyst",
                "Analyzes data and prepares reports",
                10000
        );

        Job job3 = new Job(
                "Cyber Security Specialist",
                "Protects systems from cyber threats",
                15000
        );


        Job job4 = new Job(
                "Graphic Designer",
                "Creates visual designs and branding materials",
                8000
        );
        Job job5 = new Job(
                "Digital Marketer",
                "Manages online marketing campaigns",
                9000
        );

        Job job6 = new Job(
                "Accountant",
                "Handles financial records and transactions",
                11000
        );

        ArrayList<Job> j = new ArrayList<Job>();
        ArrayList<Job> j2 = new ArrayList<Job>();
        j.add(job1);
        j.add(job2);
        j.add(job3);
        j2.add(job4);
        j2.add(job5);
        j2.add(job6);
        YoungPerson y = new YoungPerson("29907231401272", "ahmed");
        y.setJobs1(j);
        y.setJobs2(j2);
        System.out.println(y.validation());
       System.out.println(y.getAge());
//        if(!y.validateJob(job3)){
//     System.out.println("invalid job");}
        System.out.println(y.calculateBenefit(2000, 1));
        GeneralCategory p1 = new OldPerson();
        GeneralCategory p2 = new YoungPerson();

    }
}
