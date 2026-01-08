import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {
	public static void main(String[] args)
	{
		
		
		Map<Integer, AccountClass> accountspace = new HashMap<>();
		Scanner scanner = new Scanner(System.in);
		int accNum = 0;
		
		System.out.println("create account or select a current account");
		String select = scanner.nextLine();
		if(select.equals("create"))
		{
			System.out.println("Please enter your name:");
			scanner.nextLine(); // consume leftover newline if needed
			String name = scanner.nextLine();

			System.out.println("Please enter your current balance:");
			double balance = scanner.nextDouble();

			AccountClass member = new AccountClass(name, accNum, balance);
			accountspace.put(accNum, member);
			accNum++;
		}
		
		
		System.out.println("please select a command\n" + "Deposit: enter a amount you would like to deposit\n"
				+ "Withdraw: enter a amount that you would like to withdraw\n" + "Display: dispaly current account info\n"
				+ "Exit: close the application\n");
		
		String command = scanner.nextLine();
		while(!command.equals("exit") && !command.equals("Exit"))
		{
			
			switch (command) {
			case "deposit":
				System.out.print("enter amount that you want to deposit\n");
				double depoAmount = scanner.nextDouble();
				dave.deposit(depoAmount);
				break;
			case "withdraw":
				System.out.print("enter amount that you want to withdraw\n");
				double withAmount = scanner.nextDouble();
				dave.withdarw(withAmount);
				break;
			case "info":
				dave.displayInfo();
				break;
			}
			command = scanner.nextLine();
		}
		System.out.print("thank you for using the app");
		
		
				
		
	}
}
