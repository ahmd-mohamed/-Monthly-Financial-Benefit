package com.mycompany.task2;

import Categories.GeneralCategory;

public class OldPerson extends Person implements GeneralCategory {

    // Constructors
    public OldPerson() {
        super();
    }

    public OldPerson(String nationalId, String name) {
        super(nationalId, name);
    }

    public OldPerson(String nationalId, String name, Job job) {
        super(nationalId, name, job);
    }

    // Validation Method
    public String validation() {
        String cat = getCategory(getBirthYear());
        if ("old1".equals(cat) || "old2".equals(cat)) {
            return cat;
        }
        return "invalid category";
    }

    @Override
    public double calculateBenefit(double baseAmount, int month) {
        // Exception Guard: Month Validation (1 to 12)
        if (month <= 0 || month > 12) {
            throw new IllegalArgumentException("Invalid month: Month must be between 1 and 12, but received: " + month);
        }

        String category = validation();

        // Sub-Category 1 (Birth Year: 1930 – 1950)
        if ("old1".equals(category)) {
            switch (month) {
                case 1:
                    return baseAmount;
                case 2:
                    return baseAmount * 1.20; // 20% increase
                case 3:
                    return baseAmount * 1.35; // 35% increase
                default:
                    return baseAmount;        // 4th month onwards
            }
        }

        // Sub-Category 2 (Birth Year: 1960 – 1970)
        if ("old2".equals(category)) {
            if (month == 1) {
                return baseAmount * 1.20;     // 20% increase for 1st month
            }
            return baseAmount;                // Remaining months
        }

        return 0;
    }

    @Override
    public String toString() {
        return "OldPerson{name='" + getName() + "', nationalId='" + getNationalId() + "'}";
    }
}