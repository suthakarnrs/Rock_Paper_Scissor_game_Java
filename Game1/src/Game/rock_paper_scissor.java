package Game;

import java.util.Random;
import java.util.Scanner;
public class rock_paper_scissor {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		
		String[] choices = {"rock","paper","scissor"};
		String player;
		String computer;
		String again="yes";
		
		do {
			if(again.equals("yes")) {
				System.out.print("Enter the choice : ");
				player=sc.next().toLowerCase();
				
				
				
				if(!player.equals("rock")&&
						!player.equals("paper")&& 
						!player.equals("scissor")) {
					System.out.println("Invalid choice");
					continue;
					
				}
				
				computer=choices[random.nextInt(3)];
				System.out.println("computer choice : "+computer);
				
				
				
				if(player.equals("rock")&&computer.equals("scissor") 
						||player.equals("scissor")&& computer.equals("paper") 
						||player.equals("paper")&& computer.equals("rock") ) {
					System.out.println("player won");	
				}
				else if(player.equals(computer)){
					System.out.println("Match Tie");
				}else {
					System.out.println("Computer won");
				}
				
				System.out.print("do you want to play (yes/no) : ");
				again=sc.next().toLowerCase();
			
			
		}
		
		
			
			
		}while(again.equals("yes"));
		
		System.out.println("Thanks for playing...");
		
	}
	

}

