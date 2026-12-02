import java.util.Random;
import java.util.Scanner;

public class EnterCombat {
	public static void main (String [] args) {
		Random rand = new Random();
		Scanner input = new Scanner(System.in);
		//player stats
		int dodge = 1;
		int poise = 100;
		int attackSpd = 1;
		int health = 1;

		//opp stats
		int oppHealth = 1;
		int oppDodge = 1;
		int oppPoise = 100;

		//Who's turn?
		int turn = 1;

		//Opponent scenarios
		String [] oppAttack = {
			"Your opponent rushes at you and swings his sword! \n What do you do?\n",
			"Your oppenet looks to stab you in the chest! \n What do you do?\n",
			"Your opponent jumps and delivers an overhead strike! \n What do you do?\n"
		};
		while(health > 0 && oppHealth > 0) {
		if (turn ==1) {
			//Choose Which Opponent Attack
			int oppAttDEC;
			oppAttDEC = rand.nextInt(3);

			//Print the Scenario
			System.out.print(oppAttack[oppAttDEC]);

			//What will user do?
			int dec;
			System.out.print("1. Dodge\n2. Block\n3. HIT HIM FIRST!\n");
			dec = input.nextInt();

			//What Happens?
			//Dodge
			if (dec == 1) {
				
				int what;
				what = rand.nextInt(1,3);
					if (dodge == what) {
						System.out.print("You Evaded!");
						turn++;
					}
					else {
						System.out.print("He was just too quick...");
						health = health - 1;
					}
				}
			//Block
			else if (dec == 2) {
				
				int poiseBreak;
				poiseBreak = rand.nextInt(1,101);
				poise = poise - poiseBreak;
				if(poise >= 1) {
					System.out.printf("You block the attack! \n Poise is now %d\n", poise);
					turn++;
			}
				else {
					System.out.print("You're too tired to block another attack...");
					health = health - 1;
				}


			}
			//HIT HIM FIRST!!
			else if (dec == 3) {
				
				int luck;
				luck = rand.nextInt(1,6);
				if(attackSpd == luck) {
					System.out.print("He is no match for your skill! \nBefore he could hit you, you ended the fight!");
					oppHealth = oppHealth - 1;

				}
				else {
					System.out.print("It was foolish to attack....");
					health = health - 1;
			}


			}
		}
		else if (turn == 2) {
			int decAttack;
			System.out.print("Your time to strike!\nWhat will you do?\n1. Stab Him\n2. Slash Him\n3.Be patient\n");
			decAttack = input.nextInt();
			//What happens
			//Stab him
			if(decAttack == 1) {
		
				int huh;
				huh = rand.nextInt(1,3);
					if (oppDodge == huh) {
						System.out.print("HE DODGED?!");
						turn--;
					}
					else {
						System.out.print("Your blade goes straight through his chest!");
						oppHealth = oppHealth - 1;
					}
				}
			else if(decAttack == 2) {
				int bord;
				bord = rand.nextInt(1,3);
				if(bord == 1) {
					int huh;
				huh = rand.nextInt(1,3);
					if (oppDodge == huh) {
						System.out.print("HE DODGED?!");
						turn--;
					}
					else {
						System.out.print("Your blade delivers a nasty cut to your opponent's chest!");
						oppHealth = oppHealth - 1;
					}
				}
				else if(bord == 2) {
					int opppoiseBreak;
				opppoiseBreak = rand.nextInt(1,101);
				oppPoise = oppPoise - opppoiseBreak;
				if(oppPoise >= 1) {
					System.out.print("They blocked the attack!");
					turn--;
			}
				else {
					System.out.print("They are too tired to block another attack...");
					oppHealth = oppHealth - 1;
				}
				}
				}
			else if (decAttack == 3) {
				poise = poise + 25;
				turn--;
			}
			}
			
		}
		if(health < 1) {
			System.out.print("\nIt's over....");
			}
			else if(oppHealth < 1){
				System.out.print("\nYou have won!");
			}
		}


			
	}


