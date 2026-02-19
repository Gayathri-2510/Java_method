import java.util.Scanner;
class table {
public void mul(int num){
    for(int i=1;i<=10;i++) {
     System.out.println(num+" * "+i+" = "+(num*i));
    }
  
}

public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number for multiplication table");
		int num = sc.nextInt();
            	table obj=new table();
		obj.mul(num);
}
}