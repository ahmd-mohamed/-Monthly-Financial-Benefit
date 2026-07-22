package com.mycompany.task2;

public class Job {
private String name;
private String description;
private double jobAmount;

public Job() {
}

    public Job(String name, String description, double jobAmount) {
        this.name = name;
        this.description = description;
        this.jobAmount = jobAmount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getJobAmount() {
        return jobAmount;
    }

    public void setJobAmount(double jobAmount) {
        this.jobAmount = jobAmount;
    }

    @Override
    public String toString() {
        return "Job{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", baseAmount=" + jobAmount +
                '}';
    }

}
