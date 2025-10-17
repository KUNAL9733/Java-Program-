import java.io.*;
import java.util.Scanner;
public class throwform {
    public static void main(String[] args){
        System.out.println("enter the age");
        Scanner sc=new Scanner(System.in);
        int age= sc.nextInt();
        if(age<18){
            throw new ArithmeticException("not valid age");
        }
        else{
            System.out.println("valid age");
        }
    }
}
