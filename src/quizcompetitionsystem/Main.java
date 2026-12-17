package quizcompetitionsystem;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Quiz> quizList = QuizQuestionStorage.loadQuestions();
		ArrayList<Participant> participantList = new ArrayList<>();
		while(true) {
		System.out.println("=====Quiz Competition Management System=====");
		System.out.println("1.Admin Login");
		System.out.println("2.Participant Login");
		System.out.println("3.View LeaderBoard");
		System.out.println("4.Exit");
		
		int choice=0;
		while(true) {
			try {
			choice = ExceptionHandler.readInt(scanner, " Enter your Choice: ");	
			ExceptionHandler.validateChoice(choice,4);
			break;
		  }
			catch(NumberFormatException e) {
				System.out.println("Invalid Input! Please enter numbers only.");
			}
			catch(IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
		
		if(choice==1) {
		Admin admin = new Admin(1, "Sai");
		System.out.println("====Admin Login====");
		System.out.print("Enter Username : ");
		String username = scanner.nextLine();
		System.out.print("Enter Password: ");
		String password = scanner.nextLine();
		
		if(admin.login(username, password)) {
			System.out.println("Login Successful!..");
			admin.displayDetails();
			System.out.println("Welcome Sai as  Admin!....");
			int adminChoice;
             do {
		        System.out.println("\n===== ADMIN DASHBOARD =====");
		        System.out.println("1. Register Participant");
		        System.out.println("2. View Quiz Questions");
		        System.out.println("3. View Participants");
		        System.out.println("4. Logout");
               
		       try {
		    	   adminChoice = ExceptionHandler.readInt(scanner,"Enter your choice: ");
		    	   ExceptionHandler.validateChoice(adminChoice, 4);
		       }
		       catch(NumberFormatException e) {
		    	   System.out.println("Please enter numbers only!");
		    	   adminChoice =0;
		       }
		       catch(IllegalArgumentException e) {
		    	   System.out.println(e.getMessage());
		    	   adminChoice=0;
		       }
		       
              switch(adminChoice) {
               case 1:
            	   try {
           			System.out.println("=====Participant Details=====");
           			int id = ExceptionHandler.readInt(scanner, "Enter Participant ID: ");
           		
           		if(id<= 0) {
           			throw new IllegalArgumentException("Invalid ID! Please enter a positive ID");
           		}
           		boolean exists = false;
           		for(int i=0;i<participantList.size();i++) {
           			Participant existing = participantList.get(i);
           			if(existing.getUserId()==id) {
           				exists= true;
           				break;
           			}
           		}
           		if(exists) {
           			throw new IllegalArgumentException("Participant ID already exists! Please register with another ID.");
           		}
           		System.out.print("Enter Participant Name: ");
           		String name = scanner.nextLine();
           		if(name.trim().isEmpty()) {
           			throw new IllegalArgumentException("Participant name cannot be empty!");
           		}
           		
           		Participant p = new Participant(id,name);
           		participantList.add(p);
           		p.displayDetails();
           		p.welcome();
           		System.out.println("Participant Registered Successfully");
           		}
           		catch (NumberFormatException e ) {
           			System.out.println("Invalid Input! Please enter numbers only.");
           		}
           		catch(IllegalArgumentException e) {
           			System.out.println(e.getMessage());
           		}
            	   break;
            	   case 2:
            		   if(quizList.isEmpty()) {
    	            	   System.out.println("No Questions Available!");
    	               }else {
    	            	   for(int i=0; i<quizList.size();i++) {
    	            		   quizList.get(i).displayQuestions(i+1);
    	            	   }
    	            	   
    	               }
    	                break;
		            	 

		            case 3:
		            	if(participantList.isEmpty()) {
			            	   System.out.println("No Participants Registered!");
			               }else {
			            	   for(int i=0; i<participantList.size();i++) {
			            		   participantList.get(i).displayDetails();
			            	   }
			            	   
			               }
		                break;
		            case 4:
		                System.out.println("Admin Logged Out!");
		                break;

		            default:
		                break;
		        }

		    } while(adminChoice != 4);

		}else {
			System.out.println("Invalid username or password");
		}
		
		}else if (choice==2) {
		

		System.out.print("Enter Participant ID: ");
		int id = scanner.nextInt();
		scanner.nextLine();
		boolean found = false;
		for (int i=0;i< participantList.size();i++) {
			Participant p = participantList.get(i);
			if(p.getUserId()==id) {
				System.out.println("Login Successfull!");
				p.welcome();
				found = true;
				if(quizList.isEmpty()) {
					System.out.println("No questions Available!..");
				}else {
					int score=0;
					ArrayList<Quiz> randomQuestions = new ArrayList<>(quizList);
					Collections.shuffle(randomQuestions);
					for (int j=0;j<randomQuestions.size();j++) {
						Quiz q = randomQuestions.get(j);
						q.displayQuestions(j+1);
						System.out.print("Enter your Answer: ");
						int answer = scanner.nextInt();
						scanner.nextLine();
					if(answer == q.getCorrectanswer()) {
						System.out.println("Correct Answer");
						score++;
					}else {
						System.out.println("Wrong Answer");
					}
					}
					System.out.println("Quiz Completed");
					System.out.println("Your final Score: "+score);
					p.setScore(score);
				}
				
				break;
			}
		}
		if(found==false) {
			System.out.println("Participant Not Found!");
			System.out.println("Please register a Participant First!");
		}
	}
		else if (choice==3) {
			displayLeaderboard(participantList);
		}else if (choice == 4) {
   System.out.println("Thankyou!..");
		break;
	}else {
		System.out.println("Invalid Choice!...");
	}
		}
		scanner.close();
	}
	public static void displayLeaderboard(ArrayList<Participant> participantList) {
		if(participantList.isEmpty()) {
			System.out.println("No Participants Available!");
			return;
	}
		participantList.sort((p1,p2)->Integer.compare(p2.getScore(),p1.getScore()));
		System.out.println("=====Quiz LeaderBoard=====");
		System.out.println("Rank\t\tName\t\tScore");
		for(int i=0;i < participantList.size();i++) {
			Participant p = participantList.get(i);
			System.out.println((i+1)+"\t\t"+p.getName()+"\t\t"+p.getScore());
		}
	}	
	}
