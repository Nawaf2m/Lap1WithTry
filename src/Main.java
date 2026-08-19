import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //Q1
        try {
            System.out.print("Input first number: ");
            int num1 = in.nextInt();

            System.out.print("Input second number: ");
            int num2 = in.nextInt();

            System.out.println(num1 + " + " + num2 + " = " + (num1+num2));
            System.out.println(num1 + " - " + num2 + " = " + (num1-num2));
            System.out.println(num1 + " x " + num2 + " = " + (num1*num2));
            System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
            System.out.println(num1 + " mod " + num2 + " = " + (num1%num2));
            System.out.println();

        }catch (InputMismatchException e){
            System.out.println("Wrong Input");
            in.nextLine();
            System.out.println();
        }catch (ArithmeticException e){
            System.out.println("Can't dived by 0");
        }
        //Q2
        try {
            System.out.print("Input a number: ");
            int num = in.nextInt();

            for (int i = 1; i <= 10; i++){
                System.out.println(num + " x " + i + " = " + (num * i));
            }
            System.out.println();
        } catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q3
        try{
            System.out.print("Radius = ");
            double radius = in.nextDouble();

            checkRadius(radius);

            System.out.println("Perimeter is = " + 2 * Math.PI * radius);
            System.out.println("Area is = " + (Math.PI * Math.pow(radius, 2)));
            System.out.println();
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }
        //Q4
        try {
            System.out.print("Enter the count of numbers: ");
            double countOfNumbers = in.nextInt();

            int total = 0;
            for (int i = 0; i < countOfNumbers; i++){
                System.out.print("Enter an integer: ");
                total += in.nextInt();
            }
            double avr = (total / countOfNumbers);
            System.out.println("The average is: " + avr);
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }
        //Q5
        try {
            System.out.print("Input the first number: ");
            int num3 = in.nextInt();
            System.out.print("Input the second number: ");
            int num4 = in.nextInt();
            System.out.print("Input the third number: ");
            int num5 = in.nextInt();

            System.out.println("The result is: " + ((num3 + num4) == num5));
            System.out.println();
            in.nextLine();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }


        //Q6
        System.out.print("Input a word: ");
        String word = in.nextLine();
        int wordLenght = word.length();

        System.out.print("Reverse word: ");
        for (int i = 1; i <= wordLenght; i++){
            System.out.print(word.charAt(wordLenght - i));
        }
        System.out.println();
        System.out.println();

        //Q7
        try {
            System.out.print("Enter a number: ");
            int number = in.nextInt();

            if (number % 2 == 0){
                System.out.println("The number is Even");
            }
            else
                System.out.println("The number is Odd");
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q8
        try {
            System.out.print("Enter temperature in Centigrade: ");
            double centigrade = in.nextInt();

            System.out.println("Temperature in Fahrenheit is: " + (centigrade * 1.8 + 32));
            System.out.println();
            in.nextLine();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q9
        try{
            System.out.print("Input a string: ");
            String s = in.nextLine();

            System.out.print("Input a number: ");
            int index = in.nextInt();

            checkIndex(s,index);

            System.out.println("The character in index " + index + " is " + s.charAt(index));
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e);
        }
        //Q10
        try {
            System.out.print("Width = ");
            double width = in.nextDouble();
            checkWidth(width);

            System.out.print("Height = ");
            double height = in.nextDouble();
            checkHeight(height);

            System.out.println("Area is " + width + " * " + height + " = " + (width*height));
            System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + (2*(width+height)));
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }catch (ArithmeticException e) {
            System.out.println(e.getMessage());
            System.out.println();
        }

        //Q11
        try {
            System.out.print("Input first integer: ");
            int n1 = in.nextInt();

            System.out.print("Input second integer: ");
            int n2 = in.nextInt();

            if (n1 == n2){
                System.out.println(n1 + " == " + n2);
            }
            if (n1 != n2){
                System.out.println(n1 + " != " + n2);
            }
            if (n1 > n2){
                System.out.println(n1 + " > " + n2);
            }
            if (n1 >= n2){
                System.out.println(n1 + " >= " + n2);
            }
            if (n1 < n2){
                System.out.println(n1 + " < " + n2);
            }
            if (n1 <= n2){
                System.out.println(n1 + " <= " + n2);
            }
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q12
        try {
            System.out.print("Input seconds: ");
            int seconds = in.nextInt();

            checkSeconds(seconds);

            int hours = seconds / 3600;
            int reminderSeconds = seconds % 3600;

            int muints = reminderSeconds / 60;
            reminderSeconds = reminderSeconds % 60;

            System.out.println(hours + ":" + muints + ":" + reminderSeconds);
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }catch (ArithmeticException e){
            System.out.println(e);
        }
        //Q13
        try {
            System.out.print("Input first number: ");
            int x1 = in.nextInt();

            System.out.print("Input second number: ");
            int x2 = in.nextInt();

            System.out.print("Input third number: ");
            int x3 = in.nextInt();

            System.out.print("Input fourth number: ");
            int x4 = in.nextInt();

            if (x1 == x2 && x2 == x3 && x3 == x4){
                System.out.println("Numbers are equal");
            }
            else{
                System.out.println("Numbers are not equal");
            }
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q14
        try {
            System.out.print("Input a number: ");
            int x = in.nextInt();
            if (x > 0){
                System.out.println("Number is positive");
            }
            else if (x < 0) {
                System.out.println("Number is positive");
            }
            else {
                System.out.println("Number is zero");
            }
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q15
        try {
            int number1, countOfPositive = 0, countOfNegative = 0, countOfZeros = 0;
            do {
                System.out.print("Enter a number(Enter -1 to exist): ");
                number1 = in.nextInt();

                if (number1 > 0){
                    countOfPositive++;
                }
                else if (number1 < 0 && number1 != -1){
                    countOfNegative++;
                }
                else if (number1 == 0) {
                    countOfZeros++;
                }
            } while (number1 != -1);

            System.out.println(countOfPositive + " positives");
            System.out.println(countOfZeros + " zero");
            System.out.println(countOfNegative + " negatives");
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }


        //Q16
        try {
            System.out.print("Enter a number to reverse: ");
            int numberToReverse = in.nextInt();

            System.out.print("The reversed number is ");
            while (numberToReverse > 0){
                System.out.print(numberToReverse % 10);
                numberToReverse /= 10;
            }
            System.out.println();
            System.out.println();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }

        //Q17
        try {
            System.out.print("Enter the count of the numbers: ");
            int countOfNumbers = in.nextInt();

            System.out.print("Enter the number: ");
            int number = in.nextInt();
            int largest = number, smallest = number;
            for (int i = 0; i < countOfNumbers - 1; i++){
                System.out.print("Enter the number: ");
                number = in.nextInt();

                if (number > largest)
                    largest = number;

                if (number < smallest)
                    smallest = number;
            }
            System.out.println("the large number: " + largest);
            System.out.println("the small number: " + smallest);
            System.out.println();
            in.nextLine();
        }catch (InputMismatchException e){
            System.out.println("Wrong input");
            in.nextLine();
            System.out.println();
        }
        //Q18
        System.out.print("Enter String: ");
        String s1 = in.nextLine();

        int aCounts = 0;
        for (int i = 0; i < s1.length(); i++){
            if (s1.charAt(i) == 'a'){
                aCounts++;
            }
        }
        System.out.println("Number of a's: " + aCounts);
    }
    public static void checkRadius(double radius) throws ArithmeticException{
        if (radius < 0){
            throw new ArithmeticException("Radius can't be negative.");
        }
    }

    public static void checkIndex(String s, int index) throws StringIndexOutOfBoundsException{
        if (index < 0 || index >= s.length()){
            throw new StringIndexOutOfBoundsException("Index out of bounds.");
        }
    }
    public static void checkWidth(double width)throws ArithmeticException{
        if (width < 0){
            throw new ArithmeticException("Width can't be negative");
        }
    }
    public static void checkHeight(double height)throws ArithmeticException{
        if (height < 0){
            throw new ArithmeticException("Height can't be negative");
        }
    }
    public static void checkSeconds(int seconds) throws ArithmeticException{
        if (seconds < 0){
            throw new ArithmeticException("Seconds can't be negative.");
        }
    }
}