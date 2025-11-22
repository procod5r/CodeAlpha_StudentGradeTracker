import java.util.Scanner;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class StudentGradeTracker  
{
    ArrayList<Student> details = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    String course;

    public void exec(){
        setDetails();
        ArrayList<Student> tempData = getDetails();
        System.out.print("\nSummary reports for " + getCourse());
        readData();
        MathOps m = new MathOps(tempData);
    }

    public char validateScore(int score)
    {
      char grade = '-';

      if((score >= 0) && (score <= 39)) {
        grade = 'F';
      }
      else if((score >= 40) && (score <= 59)) {
        grade = 'E';
      }
      else if((score >= 60) && (score <= 69)) {
        grade = 'D';
      }
      else if((score >= 70) && (score <= 79)) {
        grade = 'C';
      }
      else if((score >= 80) && (score <= 89)) {
        grade = 'B';
      }
      else if((score >= 90) && (score <= 100)) {
        grade = 'A';
      }
      else System.out.println("Score cannot be greater than 100 or less than 0.");

      return grade;
    }
    
    // insert to the array
    public void setDetails()
    {
      String name;
      int score;
      String ans;
      char grade;

      System.out.println("Course/Subject: ");
      course = sc.nextLine();
      
      do
      {
        System.out.println("Name of student: ");
        name = sc.nextLine();
        
        // loop for when score input is invalid
        do
        {
          System.out.println("Score: ");
          score = sc.nextInt();
          grade = validateScore(score);
        }while(grade == '-');

        details.add(new Student(name, score, grade));

        // store details to file
        try
        {
          BufferedWriter myWriter = new BufferedWriter(new FileWriter("StudentData.txt"));
          for(int i = 0; i < details.size(); i++){
            myWriter.write("\n-------- Student " + (i + 1) + " --------\n");
            myWriter.write(details.get(i).toString());
          }
          myWriter.close();
        }
        catch(IOException e){
          e.printStackTrace();
        }

        System.out.println("\nDo you want to add details? (Y/N)");
        ans = sc.next().toLowerCase();
        sc.nextLine();
      } while(ans.equals("y"));
    }

    // retrieve course
    public String getCourse(){
      return course;
    }

    // retrieve arraylist
    public ArrayList<Student> getDetails() {
      return details;
    }

    public void readData() 
    {
      try
      {
        BufferedReader myReader = new BufferedReader(new FileReader("StudentData.txt"));
        String line; 
        while((line = myReader.readLine()) != null) {
          System.out.println(line);
        }
        myReader.close();
      }
      catch(IOException e){
        e.printStackTrace();
      }
    }
}


class Student
{
  String name;
  int score;
  char grade;

  public Student(String name, int score, char grade){
    this.name = name;
    this.score = score;
    this.grade = grade;
  }

  public String getName(){
    return name;
  }

  public int getScore(){
    return score;
  }

  @Override
  public String toString() {
    return "Name:   " + name + 
    "\nScore:  " + score + 
    "\nGrade:  " + grade + "\n";
  }
}

class MathOps
{
  ArrayList<Integer> scores = new ArrayList<>();
  public MathOps(ArrayList<Student> data)
  {
    for(int i = 0; i < data.size(); i++){
       scores.add(data.get(i).getScore());
    } 
    calcAvg();
    highestScore();
    lowestScore();
  }
  
  public void calcAvg()
  {
    int sum = 0;
    int avg;
    for(int i = 0; i < scores.size(); i++){
      sum += scores.get(i);  
    }
    avg = sum / scores.size();
    System.out.println("\nThe average score is " + avg);
  }

  public void highestScore()
  {
    int highest = 0;
    for (int score : scores){
      if(score > highest){
        highest = score;
      }
    }
    System.out.println("The highest score is: " + highest);
  }

  public void lowestScore()
  {
    int lowest = scores.get(0);
    for (int score : scores){
      if(score < lowest){
        lowest = score;
      }
    }
    System.out.println("The lowest score is: " + lowest); 
  }

}