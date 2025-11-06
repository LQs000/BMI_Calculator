import java.util.Scanner;

class Bmi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input Your weight (kg) = ");
        double weight=sc.nextDouble();

        System.out.print("Input Your Height (cm) = ");
        double height = sc.nextDouble();

        double heightCM = height/100;
        double bmi = weight/(heightCM*heightCM);

        System.out.println("Your BMI = "+bmi);
        String predict="";

        if(bmi<18){
            predict= "Underweight";
        }else if(bmi>=18.5 && bmi<=24.9){
            predict = "Healthy Weight";
        }else if(bmi>=25 && bmi<=29.9){
            predict ="Overweight";
        }else if(bmi>=30 && bmi<=39.9){
            predict ="Obese";
        }else if(bmi>=40 && bmi<=54){
            predict ="Extreme Obesity";
        }else{
            predict = "Please try to input again";
        }
        System.out.println(predict);
    }
}
