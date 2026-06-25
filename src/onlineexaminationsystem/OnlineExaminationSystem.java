/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package onlineexaminationsystem;

/**
 *
 * @author ADMIN
 */
import java.util.*;

class Question{
    private String questionId;
    private String questionText;
    private String[] options;
    private int correctOption;

    public Question(String questionId, String questionText, String[] options, int correctOption) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }
    
    public Boolean correctAnswer(int answer){
        if(answer==correctOption){
            return true;
        }
        else{
            return false;
        }
    }
    
    public void showQuestion(){
        System.out.println("Q"+questionId+")"+questionText);
        for(int i=0;i<options.length;i++){
             System.out.println((i+1)+")"+options[i]);       
        }
    }
    
}

class Quiz{
    private String title;
    private Boolean ispublished;
    private List<Question>Questions;

    public Quiz(String title, Boolean ispublished) {
        this.title = title;
        this.ispublished = ispublished;
        this.Questions=new ArrayList<>();
    }
    
    public void addQuestion(Question Q){
        Questions.add(Q);
    }
    
    public void displayQuiz(){
        if(Questions.isEmpty()){
            System.out.println("There is not question present in quiz.");
        }
        else{
            System.out.println("\t---Quiz Of "+title+"---");
            for(Question q:Questions){
                q.showQuestion();
            }
        }
    }

    public int grade(List<Integer> answer){
        int score=0;
        
        for(int i=0;i<Questions.size();i++){
            if(Questions.get(i).correctAnswer(answer.get(i))){
                score++;
            }
        }
        return score;
    }
    public List<Question> getQuestions() {
        return Questions;
    }
   
}

abstract class User{
    protected String id;
    protected String name;
    protected String email;

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    
}

class Student extends User{

    public Student(String id, String name, String email) {
        super(id, name, email);
    }
    
    public int attemptQuiz(Quiz quiz){
        Scanner sc=new Scanner(System.in);
        List<Integer>answers=new ArrayList<>();
        
        quiz.displayQuiz();
        
        for(Question q:quiz.getQuestions()){
            System.out.print("Enter your answer for Q"+q.getQuestionId()+" :");
            answers.add(sc.nextInt());
        }
        
        return quiz.grade(answers);
    }
    
    
}

class Instructor extends User{

    public Instructor(String id, String name, String email) {
        super(id, name, email);
    }
    
    
    
    public void addQuestionTOquiz(Quiz q,Question question){
        q.addQuestion(question);
    }
}
public class OnlineExaminationSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Instructor Object 
        Instructor I1=new Instructor("I-123","Muhammad Bilal","Bilal.Vohra@gmail.com");
        
        //Student Object
        Student S1=new Student("S-456","Malik Ayesha","Ayesha.Awan@gmail.com");
        
       //Quiz Object
        Quiz Q1=new Quiz("Java Basic",true);
        
        Question q1 =new Question("1","Which OOP concept allows multiple methods with the same name but different parameters?", new String[]{"Encapsulation", "Polymorphism", "Abstraction"},2);
        Question q2=new Question("2","Which of the following is NOT a Java access modifier?", new String[]{"public", "sealed", "private"},2);
        Question q3=new Question("3","Which loop runs at least once even if the condition is false?", new String[]{"for", "while", "do-while"},3);
        Question q4=new Question("4","Which keyword is used to create an object in Java?",new String[]{"make", "class", "new"},3);
        Question q5=new Question("5","Which keyword is used to inherit a class?",  new String[]{"this", "super", "extends"}, 3);
        
        I1.addQuestionTOquiz(Q1, q1);
        I1.addQuestionTOquiz(Q1, q2);
        I1.addQuestionTOquiz(Q1, q3);
        I1.addQuestionTOquiz(Q1, q4);
        I1.addQuestionTOquiz(Q1, q5);
        
        System.out.println("\n--- Student Attempting Quiz ---");
        int score = S1.attemptQuiz(Q1);
        
        // 4. Display results
        System.out.println("\nStudent: " + S1.getName());
        System.out.println("Score: " + score + "/" + Q1.getQuestions().size());
    }
    
}
