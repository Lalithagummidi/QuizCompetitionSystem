package quizcompetitionsystem;

import java.io.Serializable;

public class Quiz implements Serializable{
     private int displayID;
     private String question;
     private String[] options;
     private int correctanswer;
     
     public Quiz(int questionId, String question, String[] options, int correctanswer) {
    	 this.displayID = questionId;
    	 this.question = question;
    	 this.options= options;
    	 this.correctanswer = correctanswer;
     }
     public void displayQuestions(int displayID){
    	 System.out.print("QuestionId:"+displayID+"-");
    	 System.out.println(question);
    	 
    	 
    	 for(int i = 0; i<4; i++) {
             System.out.print("Option "+(i+1)+ ": ");
             System.out.println(options[i]);
         }
    	
     }
	
	 public int getCorrectanswer() {
		 return correctanswer;
	 }
     
}
