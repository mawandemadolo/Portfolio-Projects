from grade_manager import GradeManager
import json


def test_cases():
    manager = GradeManager()
    manager.load_data()

    # Test 1: Valid student
    print("\n\nTest 1 - Valid student S001:")
    report = manager.get_student_report("S001")
    print(json.dumps(report, indent=2))

    # Assertions for valid student
    assert report is not None, "Report should not be None for valid student"
    assert report["student_id"] == "S001", "Student ID should match"
    assert report["student_name"] == "John Smith", "Student name should match"
    assert report["grade_level"] == 10, "Grade level should be 10"
    assert "gpa" in report, "Report should contain GPA"
    assert 0.0 <= report["gpa"] <= 4.0, "GPA should be between 0.0 and 4.0"
    assert len(report["courses"]) > 0, "Student should have courses"
    print("All assertions passed for Test 1")

    # Test 2: Unknown student
    print("\n\nTest 2 - Unknown student S999:")
    report = manager.get_student_report("S999")
    print(json.dumps(report, indent=2))

    # Assertions for unknown student
    assert report is None, "Report should be None for unknown student"
    print("All assertions passed for Test 2")

    # Test 3: Student with missing courses
    print("\n\nTest 3 - Student S002 (has missing courses):")
    report = manager.get_student_report("S002")
    print(json.dumps(report, indent=2))

    # Assertions for student S002
    if report is not None:
        assert report["student_id"] == "S002", "Student ID should match"
        assert report["student_name"] == "Emma Wilson", "Student name should match"
        assert isinstance(report["courses"], list), "Courses should be a list"
        assert "gpa" in report, "Report should contain GPA"
        print("All assertions passed for Test 3")

    # Test 4: Valid course report
    print("\n\nTest 4 - Course report MATH101:")
    report = manager.get_course_report("MATH101")
    print(json.dumps(report, indent=2))

    # Assertions for course report
    assert report["course_code"] == "MATH101", "Course code should match"
    assert report["course_name"] == "Basic Mathematics", "Course name should match"
    assert report["teacher"] == "Mr. Johnson", "Teacher should match"
    assert report["credits"] == 3, "Credits should be 3"
    assert "grade_distribution" in report, "Should have grade distribution"
    assert "students" in report, "Should have students list"

    # Check grade distribution has all letter grades
    for grade in ['A', 'B', 'C', 'D', 'F']:
        assert grade in report["grade_distribution"], f"Grade {grade} should be in distribution"
        assert report["grade_distribution"][grade] >= 0, f"Grade {grade} count should be non-negative"
    print("All assertions passed for Test 4")

    # Test 5: Grade calculation validation
    print("\n\nTest 5 - Grade calculation validation:")
    for student_id in manager.students:
        report = manager.get_student_report(student_id)
        if report:
            for course in report["courses"]:
                percentage = course["percentage"]
                grade = course["grade"]

                # Validate grade letter matches percentage
                if percentage >= 90:
                    assert grade == "A", f"Grade should be A for {percentage}%"
                elif percentage >= 80:
                    assert grade == "B", f"Grade should be B for {percentage}%"
                elif percentage >= 70:
                    assert grade == "C", f"Grade should be C for {percentage}%"
                elif percentage >= 60:
                    assert grade == "D", f"Grade should be D for {percentage}%"
                else:
                    assert grade == "F", f"Grade should be F for {percentage}%"

                assert 0 <= percentage <= 100, f"Percentage should be 0-100, got {percentage}"
    print("All grade calculations are correct")

    print("\n"
        "\n++++++++++++++++++++++++++++++++++++"
        "\nAll done! Tests passed successfully."
        "\n++++++++++++++++++++++++++++++++++++"
    )


if __name__ == "__main__":
    test_cases()
