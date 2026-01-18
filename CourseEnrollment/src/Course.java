abstract class Course {
    String title;
    double credits;
    Subject subject;
    String instructor;
    int fee;

    enum Subject {
        JAVA, GATSD, SCALA, PYTHON
    }

    Course(String title, double credits, Subject subject, String instructor, int fee) {
        this.title = title;
        this.credits = credits;
        this.subject = subject;
        this.instructor = instructor;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return subject.toString();
    }
}