import java.util.Scanner;

public class Work03 {
	String name;
	long accNo;
	double balance;
    double withdraw;
    double deposit;

	public void deposit(int amount) {
		balance += amount;
	}

	public void withdraw(int amount) {
		balance -= amount;
	}

	public void viewBalance() {
		System.out.println("Your balance is: " + balance);
	}

	public void displayInfo() {
		System.out.println("Your name is: " + name);
		System.out.println("Your account number: " + accNo);
		System.out.println("Your account balance: " + balance);
	}

	public static void main(String[] args) {
		Work03 obj = new Work03();
        Scanner sc =new Scanner(System.in);
        System.out.println(" Enter a name :");

		String names = sc.nextLine();
        obj.name= names;
		
System.out.println("Enter bank account Number :" );
long accNos = sc.nextLong();
obj.accNo = accNos;
		
System.out.println("Enter Balance adding :" ) ;
int depos = sc.nextInt();
obj.deposit= depos;

    System.out.println("Enter withdraw Ammout :" );
    int withs = sc.nextInt();    
		obj.withdraw = withs;

		obj.viewBalance();
		obj.displayInfo();
	}
}
