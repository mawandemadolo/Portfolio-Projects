"""
This module provides functions to generate student and course reports,
and save them to JSON files for external usage.
"""

import json
from grade_manager import GradeManager


def generate_student_report(manager, student_id):
    """
    Creates a report including student information, course grades,
    averages, and calculated GPA.

    Args:
        manager (GradeManager): The grade manager instance with loaded data.
        student_id (str): The ID of the student to generate report for.

    Returns:
        dict: Student report containing name, ID, grade level, GPA, and course details.
    """

    student = manager.students[student_id]
    course_grades = student.get_course_grades()
    courses_data = []

    for course_code in student.courses:
        if course_code in manager.courses:  # Only process existing courses
            course = manager.courses[course_code]
            key = (student_id, course_code)

            if key in manager.grades:
                scores = [a['score'] for a in manager.grades[key]]
                average = sum(scores) / len(scores)
            else:
                average = 0

            courses_data.append({
                "name": course.name,
                "grade": course_grades.get(course_code, 'F'),
                "average": round(average, 2)
            })

    return {
        "name": student.name,
        "id": student.id,
        "grade_level": student.grade_level,
        "gpa": round(student.get_gpa(), 1),
        "courses": courses_data
    }


def generate_course_report(manager, course_code):
    """
    Creates a report including course information, enrolled students,
    class average, and grade distribution statistics.

    Args:
        manager (GradeManager): The grade manager instance with loaded data.
        course_code (str): The course code to generate report for.

    Returns:
        dict or None: Course report with statistics, or None if course not found.
    """

    if course_code not in manager.courses:  # Skip missing courses
        return None

    course = manager.courses[course_code]
    grade_counts = {'A': 0, 'B': 0, 'C': 0, 'D': 0, 'F': 0}

    for student in manager.students.values():
        if course_code in student.courses:
            grade = student.get_course_grades().get(course_code)
            if grade:
                grade_letter = grade[0]
                if grade_letter in grade_counts:
                    grade_counts[grade_letter] += 1

    return {
        "course_name": course.name,
        "teacher": course.teacher,
        "class_average": round(course.get_class_average(), 1),
        "grade_distribution": grade_counts
    }


def save_reports():
    """
    Loads data from the grade manager, generates reports for all students
    and courses, then saves them to separate JSON files in the data directory.
    """

    manager = GradeManager()
    manager.load_data()

    student_reports = [generate_student_report(manager, sid) for sid in manager.students]
    course_reports = [r for r in [generate_course_report(manager, cid) for cid in manager.courses] if r]

    with open('data/student_reports.json', 'w') as f:
        json.dump(student_reports, f, indent=4)

    with open('data/course_reports.json', 'w') as f:
        json.dump(course_reports, f, indent=4)


if __name__ == "__main__":
    """Calls the save_reports function"""

    save_reports()
