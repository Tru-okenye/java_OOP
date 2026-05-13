import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

class User{
    public static void main(String[]args){
        Scanner myInput= new Scanner(System.in);//scanner object
        LocalTime kenyaTime= LocalTime.now();
        LocalDate kenyaDate= LocalDate.now();
        System.out.println("Enter Username: ");
        // read string
        String userName= myInput.nextLine();
        int age= myInput.nextInt();
        System.out.println("my name is " + userName + " I am " + age + " years old");
        System.out.println(kenyaTime);
        System.out.println(kenyaDate);

    }
}