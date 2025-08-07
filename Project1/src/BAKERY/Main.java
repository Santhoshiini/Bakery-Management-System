package BAKERY;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<Bakary> list=new ArrayList<>();
		System.out.println("Enter the task No:");
		System.out.println("1.Insert the Value");
		System.out.println("2.Display the Value");
		System.out.println("3.Print the list");
		System.out.println("4.exit");
		int n=sc.nextInt();
		
		while (true) {
			sc.nextLine();
			if (n==1) {
				System.out.println("Enter the detials:(Owner Name,Bakery Name,Famous Sweet,Famous Savory,No of servents");
				String detials=sc.nextLine();
				String [] arr=detials.replaceAll("\\s+"," ").trim().split(" ");
				Bakary bk=new Bakary(arr[0],arr[1],arr[2],arr[3],Integer.parseInt(arr[4]));	
				list.add(bk);
				}
			else if (n==2) {
				if(list.isEmpty()) {
					System.out.println("The list is Empty");
				}

				for (Bakary elements:list) {
					System.out.println(elements);
				}
			}
			else if (n==3) {
				//System.out.println(list);
				List<Bakary> li=new ArrayList();
				System.out.println("Enter the name to search");
				String s=sc.nextLine();
				for(int i=0;i<list.size();i++) {
					Bakary bk=(Bakary)list.get(i);
					if(s.equals(bk.ownerName)){
						li.add(bk);
					}
				}
				if(li.isEmpty()) {
					System.out.println("User not found");
				}
				else {
					System.out.println(li);
				}
			}
			else if (n==4) {
				System.exit(0);
			}
			else {
				System.out.println("Invalid choice");
			}
			
			System.out.println("Dose you want to continue?");
			String choice=sc.nextLine();
			if (choice.equalsIgnoreCase("No")) {
				System.out.println("Your program is terminated");
				return ;
			}
			System.out.println("Enter the task No:");
			System.out.println("1.Insert the Value");
			System.out.println("2.Display the Value");
			System.out.println("3.Print the list");
			System.out.println("4.exit");
			n=sc.nextInt();
			
			
		}
	}
}
