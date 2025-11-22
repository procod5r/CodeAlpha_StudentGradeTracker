import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main{
  public static void main(String[] args){
    try
    {
      StudentGradeTracker myApp = new StudentGradeTracker();
      myApp.exec();
    }
    catch(InputMismatchException e) {
      System.out.println("Invalid input");
    }
    catch(Exception e) {
      System.out.println("An error occurred. Program terminated");
    }
  }
}
