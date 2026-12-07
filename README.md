# CSC-223 Client Relationship Management (CRM) System

## Project Overview

This project is a Java-based Client Relationship Management (CRM) system developed for CSC-223: Data Structures and Analysis of Algorithms at Tidewater Community College.

The purpose of this application is to create, retrieve, update, and delete client information through a persistent database. The system uses a control file to process instructions and perform database operations.

The application supports the four basic database operations, commonly known as CRUD:

- **Create:** Add new client records to the database.
- **Retrieve:** Search for and retrieve existing client records.
- **Update:** Modify information belonging to existing client records.
- **Delete:** Remove client records from the database.

The database is persistent, meaning information is saved between program executions rather than being lost when the application closes.

## Features

- Written in Java.
- Persistent database storage.
- Create client records.
- Retrieve records using unique start and end markers(i.e "<System>...</System>") 
- Update existing client information.
- Delete individual records matching specific criteria.
- Process multiple database operations through a control file.
- Support for Base64-encoded data.
- Support for comments and system-level commands.

## Client Information

Each client record can contain the following information:

| Field | Description |
|---|---|
| CRMID | Unique numeric identifier assigned to each client |
| GivenName | Client's first name |
| Surname | Client's last name |
| Telephone | Client's telephone number |
| PostCode | Client's postal code |

Each newly created record receives a unique CRMID that can be used to identify it during future operations.

## How the Application Works

The CRM system operates using a control file, which contains instructions that tell the application what actions to perform.

The control file is a standard ASCII text file containing commands organized by opening and closing markers.

The application recognizes several types of commands:

- **System:** Manages database settings and application operations.
- **Create:** Adds new client records.
- **Retrieve:** Searches for existing client records.
- **Update:** Modifies existing client records.
- **Delete:** Removes client records.

Data within the control file can be provided as plain text or Base64-encoded strings, depending on the command and field.

## Getting Started

### Requirements

- Java scripting language.
- Git and access to the team's GitHub repository.
- A compatible IDE(IntelliJ, VS code, etc etc).

### Installation

1. Clone the project repository from GitHub.
2. Open the downloaded project in your preferred Java development environment.
3. Ensure that Java is properly installed and configured.
4. Compile the application using the project's build instructions.
5. Prepare a control file containing the desired CRM commands.
6. Run the application and provide the control file as a command-line argument.

**Note:** Detailed compilation and execution instructions will be added once the final application structure is established.

## Control File Guidelines

When creating a control file, keep the following requirements in mind:

- Control files should be stored in the same working directory as the CRM application.
- Control tokens are case-sensitive.
- Lines beginning with `#` are treated as comments and ignored.
- Commands must use their appropriate opening and closing markers.
- Base64-encoded data may span multiple lines.
- The application processes commands until an Exit marker is encountered or the end of the file is reached.

## Development Team

This project was developed collaboratively by the following team members:

| Team Member | Role | Responsibility |
|---|---|---|
| Johnson | Program Manager | Oversees the project and coordinates the development team. |
| Darden  | Documenter | Creates and maintains project documentation, including the README and user manual. |
| Starr   | Diarist | Maintains the project's development diary and records team progress. |
| Kines   | Tester | Tests application functionality and identifies potential issues. |
| Lizarrage | Tester | Tests application functionality and identifies potential issues. |
| Peters  | Software Engineer | Develops and maintains the CRM application. |
| Horan   | Software Engineer | Develops and maintains the CRM application. |

## Project Documentation

Additional documentation will be provided as the project progresses.

- **README.md:** General project information and instructions.
- **User Manual:** Detailed instructions for operating the CRM application.
- **Development Diary:** Records of project progress and development activities.

## Project Status

This project is being developed as part of the CSC-223 Data Structure & Algorithms course requirements. Features, instructions, and documentation may be updated as development and testing continue.

---

**Course:** CSC-223 – Data Structures and Analysis of Algorithms  
**Institution:** Tidewater Community College  
**Project:** Client Relationship Management System
