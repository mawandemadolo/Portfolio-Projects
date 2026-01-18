class Course:
    """
    Represents an academic course with enrollment and grading capabilities.

    This class manages course information and provides methods to calculate
    student averages and class statistics.

    Attributes:
        code (str): Unique course identifier code.
        name (str): Full name of the course.
        teacher (str): Name of the instructor teaching the course.
        credits (int): Number of credit hours for the course.
        grades (dict): Reference to grades dictionary from GradeManager.
        students (dict): Reference to students dictionary from GradeManager.
    """


    def __init__(self, code, name, teacher, credits):
        """
        Initialise a new Course instance.

        Args:
            code (str): Unique identifier for the course.
            name (str): Full name of the course.
            teacher (str): Name of the course instructor.
            credits (int): Number of credit hours for the course.
        """
        self.code = code
        self.name = name
        self.teacher = teacher
        self.credits = credits


    def get_student_average(self, student_id):
        """
        Calculate the average score for a specific student in this course.

        Computes the arithmetic mean of all assignment scores for the given
        student in this course.

        Args:
            student_id (str): The ID of the student to calculate average for.

        Returns:
            float: The average score for the student, or 0 if no assignments found.
        """

        key = (student_id, self.code)
        assignments = self.grades.get(key, [])
        return sum(a['score'] for a in assignments) / len(assignments) if assignments else 0


    def get_class_average(self):
        """
        Calculate the overall class average for this course.

        Computes the average of all enrolled students' individual averages,
        excluding students with no recorded grades.

        Returns:
            float: The class average score, or 0 if no students have grades.
        """

        averages = [self.get_student_average(s.id) for s in self.students.values() if
                    self.code in s.courses and self.get_student_average(s.id) > 0]
        return sum(averages) / len(averages) if averages else 0

