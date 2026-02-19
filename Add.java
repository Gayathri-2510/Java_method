import java.util.Scanner;
class Add{
public void sum(int a,int b){
   System.out.println("Sum "+(a+b));
}

public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number1");
		int n1 = sc.nextInt();
		System.out.println("Enter the number2");
		int n2 = sc.nextInt();
            	Add obj=new Add();
		obj.sum(n1,n2);
}
}