package Categories;

import com.mycompany.task2.Job;

public interface Category {
public boolean validateJob(Job job);

public double calculateBenefit (double baseAmount, int month);
}
