package com.mycompany.task2;

import Categories.GeneralCategory;
import Categories.JobCategory;

import java.util.ArrayList;

public class YoungPerson extends Person implements GeneralCategory , JobCategory {
    private ArrayList<Job> jobs1 = new ArrayList<>();
    private ArrayList<Job> jobs2 = new ArrayList<>();

    public YoungPerson(String number, String ahmed) {
        super(number, ahmed);
    }

    public YoungPerson() {

    }

    public ArrayList<Job> getJobs2() {
        return jobs2;
    }

    public void setJobs2(ArrayList<Job> jobs2) {
        this.jobs2 = jobs2;
    }

    public YoungPerson(String nationalId, String name, Job job) {
        super(nationalId, name, job);
    }

    public ArrayList<Job> getJobs1() {
        return jobs1;
    }

    public void setJobs1(ArrayList<Job> jobs1) {
        this.jobs1 = jobs1;
    }

    @Override
    public boolean validateJob(Job job) {
        String category = validation();
        if (category.equals("young1")) {

            return jobs1.contains(job);
        }
        if (category.equals("young2")) {
            return jobs2.contains(job);
        }
        return false;
    }


    public YoungPerson(String nationalId, String name, Job job, ArrayList<Job> jobs1, ArrayList<Job> jobs2) {

        this.jobs1 = jobs1;


    }

    public String validation() {
        if (!getCategory(getBirthYear()).equals("young1") && !getCategory(getBirthYear()).equals("young2")) {

            return "invalid";
        } else {
            return getCategory(getBirthYear());
        }
    }

    public String validation2() {
        if (validateJob(getJob())) {
            return "invalid job";
        }
        return "";
    }

    @Override
    public double calculateBenefit(double baseAmount, int month) {

        String category = validation();
        if (category.equals("young1")) {
            if (validateJob(getJob())) {

                baseAmount += getJob().getJobAmount();
            }

            if (month == 1) {
                return baseAmount * 1.05;
            }


//            else{
//            return baseAmount+ getJob().getJobAmount();}
//
//            }
        }


        if (category.equals("young2")) {

            if (validateJob(getJob())) {

                return getJob().getJobAmount();
            }
        }
        return 0;
    }

    public ArrayList<Job> getAllJobs() {
        ArrayList<Job> allJobs = new ArrayList<>();
        allJobs.addAll(jobs1);
        allJobs.addAll(jobs2);
        return allJobs;
    }
}
/*Category 2 – Young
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
 If the selected job is removed, the job-based amount is no longer applied.
Job Validation
 Every sub-category has its own independent list of allowed jobs.
 A person can only select a job that belongs to the list assigned to their sub-category.
 Different sub-categories may have completely different job lists*/
