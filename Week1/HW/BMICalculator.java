/*
1. An organization took up the exercise to find the Body Mass Index (BMI) of all the persons in
a team of 10 members. For this create a program to find the BMI and display the height,
weight, BMI, and status of each individual
Hint =>
a. Take user input for the person's weight (kg) and height (cm) and store it in the
corresponding 2D array of 10 rows. The First Column stores the weight and the second
column stores the height in cm
b. Create a Method to find the BMI and status of every person given the person's height
and weight and return the 2D String array. Use the formula BMI = weight / (height *
height). Note unit is kg/m^2. For this convert cm to meter
c. Create a Method that takes the 2D array of height and weight as parameters. Calls the
user-defined method to compute the BMI and the BMI Status and stores in a 2D String
array of height, weight, BMI, and status.
d. Create a method to display the 2D string array in a tabular format of Person's Height,
Weight, BMI, and the Status
e. Finally, the main function takes user inputs, calls the user-defined methods, and displays
the result.
*/
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] data = new double[10][2];
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter weight (kg) for person " + (i + 1) + ":");
            data[i][0] = sc.nextDouble();
            System.out.println("Enter height (cm) for person " + (i + 1) + ":");
            data[i][1] = sc.nextDouble();
        }
        String[][] result = computeTable(data);
        display(result);
    }

    public static double calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100.0;
        return weight / (heightM * heightM);
    }

    public static String getStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 24.9) return "Normal";
        else if (bmi < 29.9) return "Overweight";
        else return "Obese";
    }

    public static String[][] computeTable(double[][] data) {
        String[][] result = new String[10][4];
        for (int i = 0; i < 10; i++) {
            double weight = data[i][0];
            double height = data[i][1];
            double bmi = calculateBMI(weight, height);
            String status = getStatus(bmi);
            result[i][0] = String.valueOf(height);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = status;
        }
        return result;
    }

    public static void display(String[][] arr) {
        System.out.println("Height(cm)\tWeight(kg)\tBMI\tStatus");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][0] + "\t\t" + arr[i][1] + "\t\t" + arr[i][2] + "\t" + arr[i][3]);
        }
    }
}
