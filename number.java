import java.util.Scanner;
class number{
public int reverse(int num){
int rev = 0;
    while (num > 0) {
        int digit = num % 10;
        rev = rev * 10 + digit;
        num = (int)num / 10;
    }
   return rev;
}

public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
            	number obj=new number();
		System.out.println("Reverse "+obj.reverse(num));
}
}