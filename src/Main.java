import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inter the first number: ");
        double nmb1 = input.nextDouble();

        System.out.println("Inter the second number: ");
        double nmb2 = input.nextDouble();

        System.out.println("Inter your operator ('+', '-', '*', '/'):");
        char operator = input.next().charAt(0);
        switch (operator){
            case '+':
                    System.out.println(nmb1+nmb2);
            case '-':
                System.out.println(nmb1-nmb2);
            case '*':
                System.out.println(nmb1*nmb2);
            case '/':
                if (nmb2 != 0) {
                    System.out.println(nmb1/nmb2);}
                else{
                        System.out.println("MAT ERROR NMB2 = 0");
                    }}
                }


        }
