package coderslab;

public class DoseCalculator {

    // Sample patient data
    public static void main(String[] args) {
        double adultDose = 200;
        double childAge = 6;
        double childWeight = 22;
        double correctedDoseYoung = calculateYoungDose(adultDose, childAge);
        System.out.println("Corrected dose of medicine for the child: " + correctedDoseYoung + " mg.");
        double correctedDoseClark = calculateClarkDose(adultDose, childWeight);
        System.out.println("Corrected dose of medicine for the child: " + correctedDoseClark + " mg.");
        double correctedDoseFried = calculateFriedDose(adultDose, childAge);
        System.out.println("Corrected dose of medicine for the child: " + correctedDoseFried  + " mg.");
    }


    // Method for calculating the corrected dose of medicine based on the corrected formula
    public static double calculateYoungDose(double adultDose, double childAgeInYears) {
        // Calculating the corrected dose for the child
        double correctedDose = adultDose * (childAgeInYears / (childAgeInYears + 12));
        return Math.round(correctedDose * 1000.0) / 1000.0;
    }

    public static double calculateClarkDose(double adultDose, double childWieght) {
        double correctedDose = adultDose * childWieght / 68;
        return Math.round(correctedDose * 1000.0) / 1000.0;
    }


    public static double calculateFriedDose(double adultDose, double childAgeInYears) {
        double correctDose = childAgeInYears * 12 * adultDose /150;
        return Math.round(correctDose * 1000.0) / 1000.0;
    }
}

