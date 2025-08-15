import java.util.Scanner;
public class one {
        public static void main(String[] args) {
            Scanner input = new Scanner (System.in);
            int num1,num2,total1, total2, total3, total4;
            System.out.print("Enter your Number:");
            num1=input.nextInt();
            System.out.print("Enter your Number:");
            num2=input.nextInt();
            total1=num1+num2;
            total2=num1-num2;
            total3=num1/num2;
            total4=num1*num2;
            System.out.println("The total of the two input numbers is:"+total1+","+total2+","+total3+","+total4);
        }
    }

