import json
import os

class Student:
    """
    This class manages student data including personal information, course enrollment,
    and provides methods to calculate GPA and retrieve course grades.

    Attributes:
        id (str): Unique identifier for the student.
        name (str): Full name of the student.
        grade_level (str): Academic grade level (e.g., "9th", "10th", etc.).
        courses (list): List of course codes the student is enrolled in.
    """


    def __init__(self, id, name, grade_level):
        """
        Initialise a new Student instance.

        Args:
            id (str): Unique identifier for the student.
            name (str): Full name of the student.
            grade_level (str): Academic grade level of the student.
        """

        self.id = id
        self.name = name
        self.grade_level = grade_level
        self.courses = []


    def add_course(self, course_code):
        """
        Validates that the course exists in the courses.json file before adding
        it to the student's course list. Prevents duplicate enrollments.

        Args:
            course_code (str): The course code to add to enrollment.

        Raises:
            ValueError: If the course code does not exist in the system.
        """

        # Load courses data
        courses_path = os.path.join(os.path.dirname(__file__), 'data', 'courses.json')
        with open(courses_path, 'r') as f:
            courses_data = json.load(f)

        # Check if course exists
        valid_codes = [course['code'] for course in courses_data['courses']]
        if course_code not in valid_codes:
            raise ValueError(f"Course {course_code} does not exist")

        # Add course if not already enrolled
        if course_code not in self.courses:
            self.courses.append(course_code)


    def get_gpa(self):
        """
        Generates GPA by averaging grade points from all enrolled courses.
        Uses a detailed grading scale with plus/minus distinctions.

        Returns:
            float: The calculated GPA on a 4.0 scale, or 0.0 if no courses.
        """

        if not self.courses:
            return 0.0

        grades_path = os.path.join(os.path.dirname(__file__), 'data', 'grades.json')
        with open(grades_path, 'r') as f:
            grades_data = json.load(f)

        grade_points = []

        for course_code in self.courses:
            # Find grades for this student and course
            course_grades = [g for g in grades_data['grades']
                             if g['student_id'] == self.id and g['course_code'] == course_code]

            if course_grades:
                # Calculate average score for the course
                assignments = course_grades[0]['assignments']
                avg_score = sum(a['score'] for a in assignments) / len(assignments)

                # Convert to 4.0 scale
                if avg_score >= 97:
                    grade_points.append(4.0)
                elif avg_score >= 93:
                    grade_points.append(3.7)
                elif avg_score >= 90:
                    grade_points.append(3.3)
                elif avg_score >= 87:
                    grade_points.append(3.0)
                elif avg_score >= 83:
                    grade_points.append(2.7)
                elif avg_score >= 80:
                    grade_points.append(2.3)
                elif avg_score >= 77:
                    grade_points.append(2.0)
                elif avg_score >= 73:
                    grade_points.append(1.7)
                elif avg_score >= 70:
                    grade_points.append(1.3)
                elif avg_score >= 67:
                    grade_points.append(1.0)
                elif avg_score >= 65:
                    grade_points.append(0.7)
                else:
                    grade_points.append(0.0)

        return sum(grade_points) / len(grade_points) if grade_points else 0.0


    def get_course_grades(self):
        """
        Calculates the average score for each course and converts it to a
        letter grade using a detailed grading scale with plus/minus distinctions.

        Returns:
            dict: Dictionary mapping course codes to letter grades (e.g., 'A+', 'B-').
                 Returns empty dict if no courses are enrolled.
        """

        if not self.courses:
            return {}

        grades_path = os.path.join(os.path.dirname(__file__), 'data', 'grades.json')
        with open(grades_path, 'r') as f:
            grades_data = json.load(f)

        course_grades = {}

        for course_code in self.courses:
            course_grades_data = [g for g in grades_data['grades']
                                  if g['student_id'] == self.id and g['course_code'] == course_code]

            if course_grades_data:
                assignments = course_grades_data[0]['assignments']
                avg_score = sum(a['score'] for a in assignments) / len(assignments)

                if avg_score >= 97:
                    letter_grade = 'A+'
                elif avg_score >= 93:
                    letter_grade = 'A'
                elif avg_score >= 90:
                    letter_grade = 'A-'
                elif avg_score >= 87:
                    letter_grade = 'B+'
                elif avg_score >= 83:
                    letter_grade = 'B'
                elif avg_score >= 80:
                    letter_grade = 'B-'
                elif avg_score >= 77:
                    letter_grade = 'C+'
                elif avg_score >= 73:
                    letter_grade = 'C'
                elif avg_score >= 70:
                    letter_grade = 'C-'
                elif avg_score >= 67:
                    letter_grade = 'D+'
                elif avg_score >= 65:
                    letter_grade = 'D'
                else:
                    letter_grade = 'F'

                course_grades[course_code] = letter_grade

        return course_grades
