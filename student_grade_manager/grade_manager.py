import json
from student import Student
from course import Course

class GradeManager:
    """
    This class handles loading/saving data from JSON files and provides
    methods for grade management and report generation.

    Attributes:
        students (dict): Dictionary mapping student IDs to Student objects.
        courses (dict): Dictionary mapping course codes to Course objects.
        grades (dict): Dictionary mapping (student_id, course_code) tuples to assignment lists.
    """


    def __init__(self):
        """Initialise GradeManager with empty data structures."""

        self.students = {}
        self.courses = {}
        self.grades = {}


    def load_data(self):
        """
        Load and parse all three JSON files, create Student/Course objects,
        populate grades dictionary.
        """

        # Load students
        with open('data/students.json', 'r') as f:
            students_data = json.load(f)
        for student_data in students_data['students']:
            student = Student(student_data['id'], student_data['name'], student_data['grade_level'])
            student.courses = student_data['courses']
            self.students[student.id] = student

        # Load courses
        with open('data/courses.json', 'r') as f:
            courses_data = json.load(f)
        for course_data in courses_data['courses']:
            course = Course(course_data['code'], course_data['name'], course_data['teacher'], course_data['credits'])
            self.courses[course.code] = course

        # Load grades
        with open('data/grades.json', 'r') as f:
            grades_data = json.load(f)
        for grade_entry in grades_data['grades']:
            key = (grade_entry['student_id'], grade_entry['course_code'])
            self.grades[key] = grade_entry['assignments']

        # Set data for each course
        for course in self.courses.values():
            course.grades = self.grades
            course.students = self.students


    def save_data(self):
        """Dump the current state back to different JSON files with proper formatting."""

        # Save students
        students_data = {
            "students": [
                {
                    "id": student.id,
                    "name": student.name,
                    "grade_level": student.grade_level,
                    "courses": student.courses
                }
                for student in self.students.values()
            ]
        }
        with open('data/students.json', 'w') as f:
            json.dump(students_data, f, indent=4)

        # Save courses
        courses_data = {
            "courses": [
                {
                    "code": course.code,
                    "name": course.name,
                    "teacher": course.teacher,
                    "credits": course.credits
                }
                for course in self.courses.values()
            ]
        }
        with open('data/courses.json', 'w') as f:
            json.dump(courses_data, f, indent=4)

        # Save grades
        grades_data = {
            "grades": [
                {
                    "student_id": key[0],
                    "course_code": key[1],
                    "assignments": assignments
                }
                for key, assignments in self.grades.items()
            ]
        }
        with open('data/grades.json', 'w') as f:
            json.dump(grades_data, f, indent=4)


    def add_grade(self, student_id, course_code, assignment_name, score):
        """
        Validates student existence, course existence, enrollment status,
        score range, assignment name, and prevents duplicate assignments.

        Args:
            student_id (str): ID of the student receiving the grade.
            course_code (str): Code of the course for the assignment.
            assignment_name (str): Name of the assignment being graded.
            score (float): Numerical score between 0 and 100.

        Raises:
            ValueError: If validation fails for any parameter.
        """

        # Validate student exists
        if student_id not in self.students:
            raise ValueError(f"Student {student_id} not found")

        # Validate course exists
        if course_code not in self.courses:
            raise ValueError(f"Course {course_code} not found")

        # Validate student is enrolled in course
        if course_code not in self.students[student_id].courses:
            raise ValueError(f"Student {student_id} is not enrolled in course {course_code}")

        # Validate score is numeric and within range
        if not isinstance(score, (int, float)) or score < 0 or score > 100:
            raise ValueError("Score must be a number between 0 and 100")

        # Validate assignment name is not empty
        if not assignment_name or not assignment_name.strip():
            raise ValueError("Assignment name cannot be empty")

        # Get or create grade entry
        key = (student_id, course_code)
        if key not in self.grades:
            self.grades[key] = []

        # Check if assignment already exists
        for assignment in self.grades[key]:
            if assignment['name'] == assignment_name:
                raise ValueError(f"Assignment '{assignment_name}' already exists for this student and course")

        # Add the new assignment
        self.grades[key].append({"name": assignment_name, "score": score})


    def get_student_report(self, student_id):
        """
        Creates a JSON report containing student information,
        course details, letter grades, percentages, and calculated GPA.

        Args:
            student_id (str): ID of the student to generate report for.

        Returns:
            dict or None: Complete student report, or None if student not found.
        """

        if student_id not in self.students:
            return None  # Return None instead of raising error

        student = self.students[student_id]
        courses_data = []
        total_points = 0
        total_credits = 0

        for course_code in student.courses:
            if course_code not in self.courses:  # Skip missing courses
                continue

            course = self.courses[course_code]
            key = (student_id, course_code)

            if key in self.grades:
                # Calculate course average
                scores = [assignment['score'] for assignment in self.grades[key]]
                course_average = sum(scores) / len(scores) if scores else 0
            else:
                course_average = 0

            # Convert to letter grade
            if course_average >= 90:
                letter_grade = 'A'
            elif course_average >= 80:
                letter_grade = 'B'
            elif course_average >= 70:
                letter_grade = 'C'
            elif course_average >= 60:
                letter_grade = 'D'
            else:
                letter_grade = 'F'

            courses_data.append({
                "course_code": course_code,
                "course_name": course.name,
                "teacher": course.teacher,
                "credits": course.credits,
                "grade": letter_grade,
                "percentage": round(course_average, 2)
            })

            # Calculate GPA components
            grade_points = {'A': 4.0, 'B': 3.0, 'C': 2.0, 'D': 1.0, 'F': 0.0}
            total_points += grade_points[letter_grade] * course.credits
            total_credits += course.credits

        gpa = round(total_points / total_credits, 2) if total_credits > 0 else 0.0

        return {
            "student_id": student.id,
            "student_name": student.name,
            "grade_level": student.grade_level,
            "gpa": gpa,
            "courses": courses_data
        }


    def get_course_report(self, course_code):
        """
        Creates a detailed report including course information, enrollment
        statistics, and grade distribution analysis.

        Args:
            course_code (str): Code of the course to generate report for.

        Returns:
            dict: Complete course report with grade distribution.

        Raises:
            ValueError: If the course code is not found.
        """

        if course_code not in self.courses:
            raise ValueError(f"Course {course_code} not found")

        course = self.courses[course_code]
        enrolled_students = []
        grade_counts = {'A': 0, 'B': 0, 'C': 0, 'D': 0, 'F': 0}

        # Find all students enrolled in this course
        for student in self.students.values():
            if course_code in student.courses:
                key = (student.id, course_code)

                if key in self.grades:
                    scores = [assignment['score'] for assignment in self.grades[key]]
                    course_average = sum(scores) / len(scores) if scores else 0
                else:
                    course_average = 0

                # Convert to letter grade
                if course_average >= 90:
                    letter_grade = 'A'
                elif course_average >= 80:
                    letter_grade = 'B'
                elif course_average >= 70:
                    letter_grade = 'C'
                elif course_average >= 60:
                    letter_grade = 'D'
                else:
                    letter_grade = 'F'

                enrolled_students.append({
                    "student_id": student.id,
                    "student_name": student.name,
                    "grade": letter_grade,
                    "percentage": round(course_average, 2)
                })

                grade_counts[letter_grade] += 1

        total_students = len(enrolled_students)

        return {
            "course_code": course.code,
            "course_name": course.name,
            "teacher": course.teacher,
            "credits": course.credits,
            "total_students": total_students,
            "grade_distribution": {
                "A": grade_counts['A'],
                "B": grade_counts['B'],
                "C": grade_counts['C'],
                "D": grade_counts['D'],
                "F": grade_counts['F']
            },
            "students": enrolled_students
        }


# Initialize the grade manager
manager = GradeManager()
manager.load_data()

# Get student report
report = manager.get_student_report("S001")


