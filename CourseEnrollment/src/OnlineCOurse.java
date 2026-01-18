public class OnlineCOurse extends Course {
    //TODO 15: include videoLessons and weeks attributes
    boolean videoLessons;
    int weeks;
    int lessons;

    OnlineCOurse(String title, double credits, Subject subject, String instructor, int fee) {
        super(title, credits, subject, instructor, fee);
    }
}
