# Week 5 Final Practical Exam - Java OOP Application

## Overview
This project is a Java console application developed for the SDC330 Week 5 Final Practical Exam. 
The application demonstrates core Object-Oriented Programming (OOP) concepts using a building management example.

The program creates several `House` objects, stores them in an `ArrayList` of type `Building`, prints the objects both iteratively and recursively,
and writes application status updates to a log file.

## Concepts Demonstrated
This application demonstrates the following programming concepts:

- Inheritance
- Composition
- Polymorphism
- Abstract Classes
- Constructors
- Access Specifiers
- Text File Data Storage and Retrieval
- Iterative Processing
- Recursive Processing

## UML Design
The project follows the UML structure provided in the assignment instructions:

- `Building` (abstract superclass)
- `House` (inherits from `Building`)
- `Door` (composition object)
- `Kitchen` (composition object)

## Project Files
| File Name | Description |
|---|---|
| `App.java` | Main application class |
| `Building.java` | Abstract superclass for buildings |
| `House.java` | House subclass extending Building |
| `Door.java` | Door object class |
| `Kitchen.java` | Kitchen object class |
| `MasonFord_log.txt` | Generated log file during runtime |

## Features
- Creates an `ArrayList<Building>` containing multiple `House` objects
- Demonstrates polymorphism through superclass references
- Prints building information iteratively
- Prints building information recursively
- Stores processing updates in a text log file
- Reads and displays log file contents

## Example Output
```text
Mason Ford - Week 5 Final Practical Exam

Iterative Printing of Buildings

This is a/an House. It has 5 rooms.
The Door is 56 inches wide and is Dark Brown in color.
The kitchen is a Modern styled kitchen with Maytag appliances.
