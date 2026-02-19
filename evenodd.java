import java.util.Scanner;
class evenodd {
public void check(int num){
    if (num %2==0) {
        	System.out.println("Even "+num);

    }
    else{
	        	System.out.println("Odd "+num);
	}
}

public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
            	evenodd obj=new evenodd();
		obj.check(num);
}
}