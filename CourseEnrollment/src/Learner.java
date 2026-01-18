public class Learner implements Assessments{

    //TODO 13: override assignmentScore() method
    public void assignmentScore(int marks) {
        this.gradeScore = (marks + this.gradeScore) / 4.1;
    }

    //TODO 14: override quizScore() method
    public void quizScore(int marks) {
        this.gradeScore = marks;
    }

    //TODO 1: declare instance variables
    private String name;
    private String course;
    private double gradeScore;

    Learner(String name, String course) {
        //TODO 2: complete constructor
        this.name = name;
        this.course = course;

    }

    public double calculateGrade() {
        //TODO 17: calculate gradeScore as per the instructions above
        return this.gradeScore;
    }
}
