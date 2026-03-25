import java.util.Scanner;



public class Test {

    static void checkAge(int age) throws InvalidAgeException{
        if(age<0 || age>100){
            throw new InvalidAgeException("Invalid age: " + age);
        }
        else{
            System.out.println("Valid age: " + age);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age:");
        int age = sc.nextInt();
        try{
            checkAge(age);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
