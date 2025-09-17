/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Student
 */
public class Lab3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //problem 1
        Scanner input = new Scanner(System.in);
        System.out.println("Input an Angle in Degrees");
        int degrees = input.nextInt();
        double radians = Math.toRadians(degrees);

        System.out.println("Choose a Function");
        System.out.println("1:Sine");              
        System.out.println("2:Cosine");
        System.out.println("3:Tangent");           
        System.out.println("4:All function");    
        int A = input.nextInt();

        switch (A) {
            case 1:
                System.out.println(Math.sin(radians));
                break;
            case 2:
                System.out.println(Math.cos(radians));
                break;
            case 3:
                System.out.println(Math.tan(radians));
                break;
            case 4:
                System.out.println(Math.sin(radians));
                System.out.println(Math.cos(radians));
                System.out.println(Math.tan(radians));
                break;
            default:
                System.out.println("Invalid Selection. Please choose 1, 2, 3, and 4");
        }
         //1. In Java (and most programming languages), the Math class trigonometric methods 
           //like Math.sin(), Math.cos(), and Math.tan(). Expect angles in radians, not degrees.
         //2. cos(θ) = 0, because division by zero is undefined.
         // 3. You can modify the program by adding options to calculate the reciprocal functions, 
          //cosecant (1/sin), secant (1/cos), and cotangent (1/tan)—and include checks to avoid division by zero
          //where the original function is undefined. This enhances functionality and ensures mathematical accuracy.
          
        //problem 2 
        System.out.println("Input an Angle in Degrees");
        int angle = input.nextInt();
        String y = "sine";
        String x = "cosine";
        String z = "tangent";

        angle %= 360;
        int quadrant = 0;
        if (angle > 0 && angle < 90) {
            quadrant = 1;
        } else if (angle > 90 && angle < 180) {
            quadrant = 2;
        } else if (angle > 180 && angle < 270) {
            quadrant = 3;
        } else if (angle > 270 && angle < 360) {
            quadrant = 4;
        }
        switch (angle) {
            case 0:
            case 360:
                System.out.println("Positive axis");
                break;
            case 90:
                System.out.println("On the positive y-axis (90°), +, 0, undefined");
                break;
            case 180:
                System.out.println("On the negative x-axis (180°), 0, -, 0");
                break;
            case 270:
                System.out.println("On the negative y-axis (270°), -, 0, undefined");
                break;

        }
        switch (quadrant) {
            case 1:
                System.out.println("location: Quadrant 1");
                System.out.println(x + ":+");
                System.out.println(y + ":+");
                System.out.println(z + ":+");
                break;
            case 2:
                System.out.println("location: Quadrant 2");
                System.out.println(x + ":-");
                System.out.println(y + ":+");
                System.out.println(z + ":-");
                break;
            case 3:
                System.out.println("location: Quadrant 3");
                System.out.println(x + ":-");
                System.out.println(y + ":-");
                System.out.println(z + ":-");
                break;
            case 4:
                System.out.println("Location: Quadrant 4");
                System.out.println(x + ":+");
                System.out.println(y + ":-");
                System.out.println(z + ":-");
                break;
        }
         //1. Normalizing angles ensures they are within a standard range (e.g., 0° to 360°), making it easier to 
        //determine the correct quadrant without confusion.
        //2. In the 1st quadrant, all functions are positive; in the 2nd, 
        //sine is positive; in the 3rd, tangent is positive; in the 4th, cosine is positive.
        //3. At 0∘, 180∘, 360∘, 0∘, 180∘, 360∘, cosine is ±1, sine is 0, 
        //and tangent is 0; at 90∘ ,270∘, 90∘, 270∘ , sine is ±1, cosine is 0, and tangent is undefined.
        
        //problem 3   
        System.out.println("Which element do you know?");
        System.out.println("1:two sides");
        System.out.println("2:one side and one angle");
        int choice = input.nextInt();
        switch (choice){
            case 1:
            System.out.println("what are the sides?");
            System.out.println("side a:");
            double a = input.nextDouble();
            System.out.println("side b:");
            double b = input.nextDouble();
            if (a <= 0 || b <= 0) {
                System.out.println("Error: Side lengths must be positive!");
                return;
            }
            double c = Math.sqrt(a * a + b * b);
            double angleA = Math.toDegrees(Math.atan(a / b));
            double angleB = Math.toDegrees(Math.atan(b / a));
            double area = 0.5 * a * b;

            System.out.println("triangle information");
            System.out.println("side a:" + a);
            System.out.println("side b:" + b);
            System.out.println("side c:" + c);
            System.out.println("Angle A:" + angleA);
            System.out.println("Angle B:" + angleB);
            System.out.println("area:" + area);
            case 2:
            System.out.println("Enter the known side:");
            double a1 = input.nextDouble();
            if (a1 <= 0) {
                System.out.println("Error: Side must be positive!");
                return;
            }

            System.out.println("Enter known angle:");
            double Angle = input.nextDouble();
            if (Angle <= 0 || Angle >= 90) {
                System.out.println("Error: Angle must be between 0 and 90 degrees.");
                return;
            }
            double B = 90 - Angle;
            double C = 90;
            double c1 = a1 / Math.sin(Math.toRadians(Angle));
            double b1 = c1 / Math.sin(Math.toRadians(B));
            double area1 = 0.5 * a1 * b1;

            System.out.println("triangle information");
            System.out.println("side a:" + a1);
            System.out.println("side b:" + b1);
            System.out.println("side c:" + c1);
            System.out.println("Angle A:" + Angle);
            System.out.println("Angle B:" + B);
            System.out.println("Angle C:" + C);
            System.out.println("area:" + area1);
            break;
            
        }
         //1. We validate that angles are less than 90° because a right triangle can only have one 90° angle, and the other two must be acute (<90°)
     //to form a valid triangle.
     //2. The program uses if-else statements to check which values are known and then applies the correct formulas (Pythagorean theorem or
     //trigonometric functions) to calculate the missing sides and angles.
     //3. If the user enters invalid values, the program prints an error message and stops before doing any calculations to avoid producing 
     //impossible results.
     
        //Problem 4
        System.out.println("Enter an angle in degree");
        double angleDeg = input.nextDouble();
        double angleRad = Math.toRadians(angleDeg);

        double sin = Math.sin(angleRad);
        double cos = Math.cos(angleRad);
        double tan = Math.tan(angleRad);
        double sec = 1 / cos;
        double sin2 = Math.sin(2 * angleRad);
        double tolerance = 1e-6;
        //Identity 1
        double lhs = Math.pow(sin, 2) + Math.pow(cos, 2);
        double rhs = 1.0;
        //Identity 2
        double lhs2 = 1 + Math.pow(tan, 2);
        double rhs2 = Math.pow(sec, 2);
        //Identity 3
        double lhs3 = sin2;
        double rhs3 = 2 * sin * cos;
        System.out.println("\nChoose identity to verify:");
        System.out.println("1 - sin²θ + cos²θ = 1");
        System.out.println("2 - 1 + tan²θ = sec²θ");
        System.out.println("3 - sin(2θ) = 2sinθcosθ");

        int choice1 = input.nextInt();

        switch (choice1) {
            case 1:
                if (Math.abs(lhs - rhs) < tolerance) {
                    System.out.println("The identity sin²θ + cos²θ = 1 holds true.");
                } else {
                    System.out.println("The identity sin²θ + cos²θ = 1 does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs - rhs));
                }
                System.out.println("lhs = " + lhs + " rhs = " + rhs);
                break;

            case 2:
                if (Math.abs(lhs2 - rhs2) < tolerance) {
                    System.out.println("The identity 1 + tan²θ = sec²θ holds true.");
                } else {
                    System.out.println("The identity 1 + tan²θ = sec²θ does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs2 - rhs2));
                }
                System.out.println("lhs = " + lhs2 + " rhs = " + rhs2);
                break;

            case 3:
                if (Math.abs(lhs3 - rhs3) < tolerance) {
                    System.out.println("The identity sin(2θ) = 2sinθcosθ holds true.");
                } else {
                    System.out.println("The identity sin(2θ) = 2sinθcosθ does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs3 - rhs3));
                }
                System.out.println("lhs = " + lhs3 + " rhs = " + rhs3);
                break;

            default:
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
        }
         //1. We need a tolerance because floating-point numbers are approximations, and tiny rounding errors can make two values that should be equal
     //appear slightly different.
     //2. The identity sin²θ + cos²θ = 1 is most susceptible because squaring and adding floating-point approximations can accumulate small errors, 
     //making the result slightly less than or greater than 1.
     //3. You could extend the program by adding more identities (e.g., cos(2θ) = cos²θ - sin²θ) and using the same comparison logic, or by allowing users
     //to enter custom expressions to verify dynamically.
     
     //Problem 5
        System.out.println("Enter amplitude:");
        double amp = input.nextDouble();
        System.out.println("Enter frequency(Hz):");
        double Hz = input.nextDouble();
        System.out.println("Enter phase shift(degree):");
        double psD = input.nextDouble();
        System.out.println("Enter time(seconds):");
        double time = input.nextDouble();

        double psR = Math.toRadians(psD);
        double omega = 2 * Math.PI * Hz;
        double Y = amp * Math.sin(omega * time + psR);

        System.out.printf("%nInstantaneous value at t=%.4fs: %.4f%n", time, Y);
        double Angle = (omega * time + psR) % (2 * Math.PI);
        
        if (Angle < 0) {
    Angle += 2 * Math.PI;
}


int waveState; 
if (Math.abs(Math.sin(Angle) - 1.0) < tolerance) {
    waveState = 1;
} else if (Math.abs(Math.sin(Angle) + 1.0) < tolerance) {
    waveState = 2;
} else if (Math.abs(Math.sin(Angle)) < tolerance) {
    waveState = 3;
} else {
    waveState = 4;
}


switch (waveState) {
    case 1:
        System.out.println("The wave is at a PEAK.");
        break;
    case 2:
        System.out.println("The wave is at a TROUGH.");
        break;
    case 3:
        System.out.println("The wave is at a ZERO-CROSSING.");
        break;
    case 4:
        System.out.println("The wave is at a general position (not exactly peak/trough/zero).");
        break;
    default:
        System.out.println("Unknown wave state.");
        break;
}
    }
    
}
