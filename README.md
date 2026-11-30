Homework 02 Student Management CRUD (Create, read, update, delete) App
DESCRIPTION:
  This android studio application was made to allow an admin to manage student records and college majors through a simple interface. When using this app, admins can create student and major data, read current student and major data, update student and major data, and delete current students. 
LAYOUT:
  Main screen displays list of students stored in the database. Allows admin to search, update, and create once the specific buttons are pressed. When the buttons are pressed, the admin is brought to a new page. Add student screen allows admin to enter student data and provides a spinner containing current majors.
  The system also checks that all fields are completed before accepting.
  Student details screen displays information of selected student from main menu list.
  Update student screen allows admin to update student data.
  Search students allows students to be searched from different criteria (name, user, gpa, etc.)
  Add major screen allows admin to add in new majors by providing a full name and a prefix for the major.
DATABASE:
  App uses SQLite through DatabaseHelper.java class. Database is named StudentManagement.db and contains two tables (students table and majors table) in order to allow for persistent data.
CHALLENGES:
  I experienced many issues with Microsoft defender hindering performance and personal technical issues while making this app. My emulator had many issues during testing and took hours to work. Making the database itself was challenging and required a lot of debugging to ensure that student and major info was stored correctly. The DatabaseHelper class required many methods to insert, retrieve, update, delete, and search for records. I also had to make sure students and majors were not duplicated within the system, which took some time to implement as well.
