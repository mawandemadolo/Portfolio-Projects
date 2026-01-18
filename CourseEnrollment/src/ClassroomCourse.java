public class ClassroomCourse extends Course {

    //TODO 6: add instance variables
    String school;
    String session;
    String instructor;
    int fee;
    Subject subject;

    ClassroomCourse(Subject subject, String instructor, int fee, String school, String session) {
        //TODO 7: call superclass constructor
        super(subject.toString(), 0, subject, instructor, fee);

        //complete constructor code
        this.school = school;
        this.session = session;
        this.instructor = instructor;
        this.fee = fee;
        this.subject = subject;

    }

    public void displayCourseList() {
        System.out.println("Available courses");
        System.out.println("1. Java");
        System.out.println("2. Java Online");
        System.out.println("3. JavaScript");
        System.out.println("4. JavaScript Online");
    }

    public Course getCourseDetails(int choice) {
        return this;
    }

}
