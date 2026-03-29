import java.util.Scanner;

class binary1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int number = sc.nextInt();
        int modnum;
        StringBuilder sb = new StringBuilder();

        if(number == 0) {
            System.out.println("Binary: 0");
        } else {
            while (number > 0) {
                modnum = number % 2;
                sb.append(modnum);
                number = number / 2;

            }System.out.print("Binary:" + sb.reverse().toString());
        }
    }
}