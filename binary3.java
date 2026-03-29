import java.util.Scanner;

class binary3 {

    public static String Calculatebinary(int number) {
        int modnum;
        String S = "";

        if (number == 0) {
            S = "0";
        }
        while(number > 0) {
            modnum = number % 2;
            S = modnum + S;
            number = number / 2;
        }
        return S;

            
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int number = sc.nextInt();

        String converted_string = Calculatebinary(number);

        System.out.println("BINARY : " + converted_string);
    }
}