import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter name: ");
        String name = scanner.nextLine();
        
        //TODO 8: declare and initialize the object of ClassroomCourse class
        ClassroomCourse course = new ClassroomCourse(Course.Subject.JAVA, "John Doe", 500, "ABC School", "Morning");

        //TODO 18: display course list and accept user choice
        course.displayCourseList();
        System.out.println("Enter course code :");
        int courseCode = scanner.nextInt();

        //TODO 19: initialize object of chose course
        Course chosenCourse = course.getCourseDetails(courseCode);

        //TODO 9: declare and initialize the Learner object.
        Learner learner = new Learner(name, "Java Online");

        System.out.println("Enter assignment marks (max 100 for classroom course, 30 for online course)");
        int assignmentMarks = scanner.nextInt();
        
        System.out.println("Enter quiz marks (max 30 for classroom course, 10 for online course)");
        int quizMarks = scanner.nextInt();

        //TODO 21: call quizScore() method
        learner.quizScore(quizMarks);

        //TODO 22: call assignmentScore() method
        learner.assignmentScore(assignmentMarks);

        System.out.println("Grade score: " + learner.calculateGrade());
        System.out.println("Congratulations " + name + " you have successfully passed the Java Online course");
        
        scanner.close();
    }
}