# Student Grade Manager

A comprehensive grade management system built with Python, featuring multi-module architecture, JSON persistence, and detailed reporting capabilities.

## Overview

This application manages student grades, courses, and generates detailed academic reports. It demonstrates professional Python development practices including object-oriented design, data validation, and comprehensive error handling.

## Features

- **Multi-Module Architecture**: Separate classes for Student, Course, and GradeManager
- **JSON Data Persistence**: Load and save data from structured JSON files
- **GPA Calculation**: Automatic GPA computation with standard grading scale
- **Dual Reporting**: Both student and course-level reports
- **Data Validation**: Comprehensive input validation and error handling
- **Grade Distribution**: Statistical analysis of course performance

## Architecture

### Core Modules

- **`student.py`**: Student data model with course enrollment tracking
- **`course.py`**: Course information and grade management
- **`grade_manager.py`**: Central system for data management and operations
- **`report.py`**: Report generation and formatting utilities

### Data Structure

```
data/
├── students.json    # Student information and course enrollments
├── courses.json     # Course details and instructor information
└── grades.json      # Assignment grades and scores
```

## Key Functionality

### Grade Management
- Add grades with comprehensive validation
- Prevent duplicate assignments
- Enforce enrollment requirements
- Score range validation (0-100)

### Report Generation
- **Student Reports**: Individual academic performance with GPA
- **Course Reports**: Class statistics and grade distribution
- **JSON Output**: Structured data for further processing

### Data Validation
- Student existence verification
- Course enrollment validation
- Score range checking (0-100)
- Assignment name validation
- Duplicate assignment prevention

## Usage

```python
from grade_manager import GradeManager

# Initialize system
manager = GradeManager()
manager.load_data()

# Add a grade
manager.add_grade("S001", "CS101", "Midterm Exam", 87.5)

# Generate student report
student_report = manager.get_student_report("S001")

# Generate course report
course_report = manager.get_course_report("CS101")

# Save changes
manager.save_data()
```

## Sample Data Structure

### Students JSON
```json
{
  "students": [
    {
      "id": "S001",
      "name": "Alice Johnson",
      "grade_level": "Sophomore",
      "courses": ["CS101", "MATH201", "ENG102"]
    }
  ]
}
```

### Grades JSON
```json
{
  "grades": [
    {
      "student_id": "S001",
      "course_code": "CS101",
      "assignments": [
        {"name": "Midterm Exam", "score": 87.5},
        {"name": "Final Project", "score": 92.0}
      ]
    }
  ]
}
```

## Grading Scale

| Percentage | Letter Grade | GPA Points |
|------------|--------------|------------|
| 90-100     | A            | 4.0        |
| 80-89      | B            | 3.0        |
| 70-79      | C            | 2.0        |
| 60-69      | D            | 1.0        |
| 0-59       | F            | 0.0        |

## Sample Reports

### Student Report
```json
{
  "student_id": "S001",
  "student_name": "Alice Johnson",
  "grade_level": "Sophomore",
  "gpa": 3.67,
  "courses": [
    {
      "course_code": "CS101",
      "course_name": "Introduction to Programming",
      "teacher": "Dr. Smith",
      "credits": 3,
      "grade": "A",
      "percentage": 89.75
    }
  ]
}
```

### Course Report
```json
{
  "course_code": "CS101",
  "course_name": "Introduction to Programming",
  "teacher": "Dr. Smith",
  "credits": 3,
  "total_students": 25,
  "grade_distribution": {
    "A": 8, "B": 10, "C": 5, "D": 2, "F": 0
  },
  "students": [...]
}
```

## Error Handling

### Validation Errors
- **Student Not Found**: Returns None for missing students
- **Course Not Found**: Raises ValueError for invalid courses
- **Enrollment Check**: Validates student enrollment in course
- **Score Validation**: Ensures scores are between 0-100
- **Duplicate Prevention**: Prevents duplicate assignment names

### File Operations
- **JSON Loading**: Handles malformed JSON files
- **File Access**: Manages file permission issues
- **Data Integrity**: Validates data structure consistency

## Technical Features

### Object-Oriented Design
- **Encapsulation**: Private data with public interfaces
- **Separation of Concerns**: Each class has specific responsibilities
- **Data Modeling**: Clean representation of academic entities

### Data Processing
- **JSON Serialization**: Efficient data storage and retrieval
- **Statistical Analysis**: Grade distribution calculations
- **Report Generation**: Formatted output for various stakeholders

### Professional Practices
- **Comprehensive Documentation**: Detailed docstrings and comments
- **Error Handling**: Graceful failure and recovery
- **Data Validation**: Input sanitization and verification
- **Modular Design**: Reusable and maintainable code structure

## Skills Demonstrated

- **Python OOP**: Classes, inheritance, and encapsulation
- **JSON Processing**: Data serialization and deserialization
- **Data Validation**: Input sanitization and error prevention
- **Statistical Analysis**: Grade distribution and GPA calculations
- **Report Generation**: Structured data output and formatting
- **Error Handling**: Comprehensive exception management
- **File I/O**: JSON file operations and data persistence
- **Software Architecture**: Multi-module system design

## Dependencies

- **Python**: 3.6+
- **Standard Library**: json module
- **No External Dependencies**: Pure Python implementation

## Author

**Mawande Madolo** - Educational Management System

---

*This project demonstrates professional Python development practices for academic data management and reporting.*