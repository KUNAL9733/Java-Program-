public class exceptionhandling {
    public static void main(String[]args) {
        try {
            int a = 0;
            int i[] = {1, 2, 3};
            double d = 90/a;
            int c = i[1] + i[4];
            System.out.println("value of d is : " + d);
            System.out.println("value of c is : " + c);
        } catch (ArithmeticException a1)
        {
            System.out.println("not valid");
        }
        catch (ArrayIndexOutOfBoundsException a2)
        {
            System.out.println("array index out of bound");
        }
    }

}
