import java.util.ArrayList;
import java.util.List;

public class AccountClass {
	 private String accName;
	 private int accNum;
	 private double balence;
	 private  int passWord;
	 private List<String> history = new ArrayList<>();

	public AccountClass(String accName,int accNum,double balence)
	{
		this.accName = accName;
		this.accNum = accNum;
		this.balence = balence;
	}
	public void deposit(double amount)
	{
		
		balence +=amount;
		history.add("you deposited: " + String.valueOf(amount) + " current amount: " + String.valueOf(balence));
	}
	public void withdarw(double amount)
	{
		balence -= amount;
		history.add("you withdrew: " + String.valueOf(amount) + " current amount: " + String.valueOf(balence));
	}
	public void displayInfo()
	{
		System.out.println("Account Name: " + accNum);
		System.out.println("Account Number: " + accNum);
		System.out.println("Balence: " + balence);
		
		
	}
	public void displayHistory()
	{
		for(String entries : history)
		{
			System.out.print(entries);
		}
	}
	
	
	
}
