import java.util.Scanner;

class binary2 {

    public static int[] CalculateBinary(int number) {
        int modnum;
        int count = 0;
        int temp = number;

         while (temp > 0) {
            temp = temp / 2;
            count++;
        }

        int index = 0;
        int[] ArrayA = new int[count];
        while (number > 0) {
            modnum = number % 2;
            ArrayA[index] = modnum;
            index = index + 1;
            number = number / 2;    
        }
        return ArrayA;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int number = sc.nextInt();

        int[] ArrayA = CalculateBinary(number);
        System.out.print("BINARY : ");
        for(int i = ArrayA.length - 1; i >= 0;i--)
            System.out.print(ArrayA[i]);
    }
}