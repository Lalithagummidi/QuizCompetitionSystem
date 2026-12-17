package quizcompetitionsystem;

import java.io.*;
import java.util.ArrayList;

public class QuizQuestionStorage {
	
	public static void saveQuestions(ArrayList<Quiz>quizList) {
		try {
			ObjectOutputStream output = new ObjectOutputStream(
					new FileOutputStream("quizdata.ser"));
			output.writeObject(quizList);
			output.close();
			System.out.println("Questions Saved Successfully!..");
		}catch(IOException e) {
			System.out.println("Saving Error: "+e.getMessage());
		}
	}
	
	public static ArrayList<Quiz> loadQuestions(){
	  ArrayList<Quiz> quizList = new ArrayList<>();
	  try {
		  ObjectInputStream input = new ObjectInputStream(
				  new FileInputStream("quizdata.ser"));
		  quizList = (ArrayList<Quiz>)input.readObject();
		  input.close();
	  } catch (FileNotFoundException e ) {
		  quizList.add(new Quiz(1, "What is Java?",
                  new String[]{"Language", "OS", "Browser", "Database"}, 1));

          quizList.add(new Quiz(2, "Which keyword creates an object?",
                  new String[]{"class", "new", "static", "void"}, 2));

          quizList.add(new Quiz(3, "Which keyword is used for inheritance?",
                  new String[]{"implements", "extends", "import", "super"}, 2));
          
          quizList.add(new Quiz(4, "What is the Full Form of JDK ?",
                  new String[]{"Jakarta Developing Kit", "Just Development Kit", "Java Development Kit", " Java Deployment Kit"}, 3));
          
          quizList.add(new Quiz(5, "How many primitive data types are available in Java ?",
                  new String[]{"6", "9", "7", "8"}, 4));

          saveQuestions(quizList);

      } catch (IOException | ClassNotFoundException e) {
          System.out.println("Loading Error: " + e.getMessage());
      }

      return quizList;
  }
}
	  


