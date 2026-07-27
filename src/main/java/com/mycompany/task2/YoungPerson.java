package com.mycompany.task2;

import Categories.GeneralCategory;
import Categories.JobCategory;
import java.util.ArrayList;

public class YoungPerson extends Person implements GeneralCategory, JobCategory {
    private ArrayList<Job> jobs1 = new ArrayList<>();
    private ArrayList<Job> jobs2 = new ArrayList<>();

    // Constructors
    public YoungPerson() {
        super();
    }

    public YoungPerson(String nationalId, String name) {
        super(nationalId, name);
    }

    public YoungPerson(String nationalId, String name, Job job) {
        super(nationalId, name, job);
    }

    public YoungPerson(String nationalId, String name, Job job, ArrayList<Job> jobs1, ArrayList<Job> jobs2) {
        super(nationalId, name, job);
        setJobs1(jobs1);
        setJobs2(jobs2);
    }


    public ArrayList<Job> getJobs1() {
        return jobs1;
    }

    public void setJobs1(ArrayList<Job> jobs1) {
        this.jobs1 = (jobs1 != null) ? jobs1 : new ArrayList<>();
    }

    public ArrayList<Job> getJobs2() {
        return jobs2;
    }

    public void setJobs2(ArrayList<Job> jobs2) {
        this.jobs2 = (jobs2 != null) ? jobs2 : new ArrayList<>();
    }

    // Validation Methods
    public String validation() {
        String cat = getCategory(getBirthYear());
        if ("young1".equals(cat) || "young2".equals(cat)) {
            return cat;
        }
        return "invalid";
    }

    @Override
    public boolean validateJob(Job job) {

        if (job == null) {
            return false;
        }

        String category = validation();
        if ("young1".equals(category)) {
            return jobs1.contains(job);
        } else if ("young2".equals(category)) {
            return jobs2.contains(job);
        }
        return false;
    }

    public String validation2() {
        if (!validateJob(getJob())) {
            return "invalid job";
        }
        return "";
    }

    @Override
    public double calculateBenefit(double baseAmount, int month) {
        // Exception Guard 2: Month Range Validation
        if (month <= 0 || month > 12) {
            throw new IllegalArgumentException("Invalid month: Month must be between 1 and 12, but received: " + month);
        }

        String category = validation();
        Job currentJob = getJob();

        if ("young1".equals(category)) {
            // Exception Guard 3: Safe Job Null Check قبل استدعاء getJobAmount()
            if (currentJob != null && validateJob(currentJob)) {
                baseAmount += currentJob.getJobAmount();
            }
            return (month == 1) ? baseAmount * 1.05 : baseAmount;
        }

        if ("young2".equals(category)) {
            // Exception Guard 4: Safe Job Null Check
            if (currentJob != null && validateJob(currentJob)) {
                return currentJob.getJobAmount();
            }
            return 0;
        }

        return 0;
    }

    public ArrayList<Job> getAllJobs() {
        ArrayList<Job> allJobs = new ArrayList<>(jobs1);
        allJobs.addAll(jobs2);
        return allJobs;
    }
}