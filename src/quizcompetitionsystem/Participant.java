package quizcompetitionsystem;

public class Participant extends User{
	private int score;
	public Participant( int userId, String name) {
    	super(userId, name);
	}
	 public void welcome() {
		 System.out.println("Welcome, "+getName()+"!");
	 }
	 public int getScore() {
		 return score;
	 }
	 public void setScore(int score) {
		 this.score = score;
	 }
	 
}
