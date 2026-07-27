package com.mycompany.task2;

import Categories.GeneralCategory;

public class OldPerson extends Person implements GeneralCategory {
    public OldPerson() {

    }
//    public boolean validateJob(Job job) {
//        return true;
//    }


    public String validation() {
        if (!getCategory(getBirthYear()).equals("old1") && !getCategory(getBirthYear()).equals("old2")) {

            return "invalid category ";
        } else {
            return getCategory(getBirthYear());
        }
    }

    public OldPerson(String nationalId, String name) {
        super(nationalId, name);
    }

    @Override
    public double calculateBenefit(double baseAmount, int month) {

        String category = validation();
        if (category.equals("old1")) {
            if (month == 1) {
                return baseAmount;
            }
            if (month == 2) {
                return baseAmount * 1.2;
            }
            if (month == 3) {
                return baseAmount * 1.35;
            } else {
                return baseAmount;
            }
        }
        if (category.equals("old2")) {
            if (month == 1) {
                return baseAmount * 1.2;
            }
            return baseAmount;
        }
        return 0;


    }

    @Override
    public String toString() {
        return "OldPerson{}";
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