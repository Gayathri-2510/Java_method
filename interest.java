import java.util.Scanner;
class interest {
public void calc(int p,int r,int t){
    int si=(p*r*t)/100;
    System.out.println("Simple Interest "+si);
    }

public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the prinicipal amount");
		int p = sc.nextInt();
		System.out.println("Enter the rate of interest");
		int r = sc.nextInt();
		System.out.println("Enter the time");
		int t = sc.nextInt();
            	interest obj=new interest();
		obj.calc(p,r,t);
}
}