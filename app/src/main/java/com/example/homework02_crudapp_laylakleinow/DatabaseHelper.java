package com.example.homework02_crudapp_laylakleinow;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: create and manages the student management database, handles adding, deleting, updating, etc.

public class DatabaseHelper extends SQLiteOpenHelper
{
    //database info
    private static final String database_name = "StudentManagement.db";
    private static final int database_version = 1;

    //table names
    private static final String students_table_name = "Students";
    private static final String majors_table_name = "Majors";

    //constructor
    public DatabaseHelper(Context c)
    {
        //create or open the database
        super(c, database_name, null, database_version);
    }

    //called when the database is first created
    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //create the students table
        db.execSQL("CREATE TABLE " + students_table_name + " (firstName varchar(50), " + "lastName varchar(50), " + "username varchar(50) primary key not null, " +
                "email varchar(100), " + "age integer, " + "gpa real, " + "major varchar(100));");

        //create the majors table
        db.execSQL("CREATE TABLE " + majors_table_name + " (majorId integer primary key autoincrement not null, " + "majorName varchar(100) unique not null, " +
                "majorPrefix varchar(20) unique not null);");
    }

    //called when the database version changes
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        //delete existing tables
        db.execSQL("DROP TABLE IF EXISTS " + students_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + majors_table_name + ";");

        //recreate the tables
        onCreate(db);
    }

    //check whether a student username already exists
    public boolean studentUsernameExists(String username)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        String checkUsername = "SELECT count(username) FROM " + students_table_name + " WHERE username = '" + escapeSqlString(username) + "';";

        Cursor cursor = db.rawQuery(checkUsername, null);

        cursor.moveToFirst();

        int count = cursor.getInt(0);

        cursor.close();
        db.close();

        return count != 0;
    }

    //add a student to the database
    public boolean addStudentToDB(Student s)
    {
        //check whether the username already exists
        if(studentUsernameExists(s.getUsername()))
        {
            return false;
        }

        //get a writable database
        SQLiteDatabase db = this.getWritableDatabase();

        //create the sql insert statement
        String insertStudent = "INSERT INTO " + students_table_name + " (firstName, lastName, username, email, age, gpa, major) " +
                "VALUES ('" + escapeSqlString(s.getFirstName()) + "', '" + escapeSqlString(s.getLastName()) + "', '" +
                escapeSqlString(s.getUsername()) + "', '" + escapeSqlString(s.getEmail()) + "', " + s.getAge() + ", " +
                s.getGpa() + ", '" + escapeSqlString(s.getMajor()) + "');";

        //execute the insert statement
        db.execSQL(insertStudent);

        db.close();

        return true;
    }

    //get all students from the database
    public ArrayList<Student> getAllStudents()
    {
        ArrayList<Student> listOfStudents = new ArrayList<>();

        String selectAll = "SELECT * FROM " + students_table_name + ";";

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectAll, null);

        //loop through all returned students
        if(cursor.moveToFirst())
        {
            do
            {
                String firstName = cursor.getString(0);
                String lastName = cursor.getString(1);
                String username = cursor.getString(2);
                String email = cursor.getString(3);
                int age = cursor.getInt(4);
                double gpa = cursor.getDouble(5);
                String major = cursor.getString(6);

                //create a student object
                Student s = new Student(firstName, lastName, username, email, age, gpa, major);

                //add student to the arraylist
                listOfStudents.add(s);
            }
            while(cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listOfStudents;
    }

    //get one student using their username
    public Student getStudentGivenUsername(String username)
    {
        Student selectedStudent = null;

        String selectStudent = "SELECT * FROM " + students_table_name + " WHERE username = '" + escapeSqlString(username) + "';";

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStudent, null);

        if(cursor.moveToFirst())
        {
            String firstName = cursor.getString(0);
            String lastName = cursor.getString(1);
            String studentUsername = cursor.getString(2);
            String email = cursor.getString(3);
            int age = cursor.getInt(4);
            double gpa = cursor.getDouble(5);
            String major = cursor.getString(6);

            selectedStudent = new Student(firstName, lastName, studentUsername, email, age, gpa, major);
        }

        cursor.close();
        db.close();

        return selectedStudent;
    }

    //delete a student using their username
    public void deleteStudentGivenUsername(String username)
    {
        String deleteStudent = "DELETE FROM " + students_table_name + " WHERE username = '" + escapeSqlString(username) + "';";

        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL(deleteStudent);

        db.close();
    }

    //update an existing student's info
    public void updateStudent(Student s)
    {
        //get the student's info
        String firstName = s.getFirstName();
        String lastName = s.getLastName();
        String email = s.getEmail();
        int age = s.getAge();
        double gpa = s.getGpa();
        String major = s.getMajor();
        String username = s.getUsername();

        //create the sql update statement
        String updateStudent = "UPDATE " + students_table_name + " SET firstName = '" + escapeSqlString(firstName) + "', lastName = '" + escapeSqlString(lastName) +
                "', email = '" + escapeSqlString(email) + "', age = " + age + ", gpa = " + gpa + ", major = '" + escapeSqlString(major) + "' WHERE username = '" +
                escapeSqlString(username) + "';";

        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL(updateStudent);

        db.close();
    }

    //check whether a major name or prefix already exists
    public boolean majorExists(String majorName, String majorPrefix)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        String checkMajor = "SELECT count(majorId) FROM " + majors_table_name + " WHERE majorName = '" + escapeSqlString(majorName) +
                "' OR majorPrefix = '" + escapeSqlString(majorPrefix) + "';";

        Cursor cursor = db.rawQuery(checkMajor, null);

        cursor.moveToFirst();

        int count = cursor.getInt(0);

        cursor.close();
        db.close();

        return count != 0;
    }

    //add a new major to the database
    public boolean addMajorToDB(Major m)
    {
        //make sure the major does not already exist
        if(majorExists(m.getMajorName(), m.getMajorPrefix()))
        {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();

        String insertMajor = "INSERT INTO " + majors_table_name + " (majorName, majorPrefix) VALUES ('" + escapeSqlString(m.getMajorName()) + "', '" + escapeSqlString(m.getMajorPrefix()) + "');";

        db.execSQL(insertMajor);

        db.close();

        return true;
    }

    //get all majors from the database
    public ArrayList<Major> getAllMajors()
    {
        ArrayList<Major> listOfMajors = new ArrayList<>();

        String selectAll = "SELECT * FROM " + majors_table_name + " ORDER BY majorName;";

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectAll, null);

        if(cursor.moveToFirst())
        {
            do
            {
                int majorId = cursor.getInt(0);
                String majorName = cursor.getString(1);
                String majorPrefix = cursor.getString(2);

                //create a major object
                Major m = new Major(majorId, majorName, majorPrefix);

                listOfMajors.add(m);
            }
            while(cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listOfMajors;
    }

    //get only major names for the spinners
    public ArrayList<String> getAllMajorNames()
    {
        ArrayList<String> listOfMajorNames = new ArrayList<>();

        String selectNames = "SELECT majorName FROM " + majors_table_name + " ORDER BY majorName;";

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectNames, null);

        if(cursor.moveToFirst())
        {
            do
            {
                String majorName = cursor.getString(0);

                listOfMajorNames.add(majorName);
            }
            while(cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listOfMajorNames;
    }

    //search for students using multiple criteria
    public ArrayList<Student> findStudentsGivenCriteria(String firstName, String lastName, String username, String major, String minGpa, String maxGpa)
    {
        ArrayList<Student> listOfStudents = new ArrayList<>();

        //start the sql select statement
        String selectStatement = "SELECT * FROM " + students_table_name + " WHERE ";

        //first name filter
        if(firstName.isEmpty())
        {
            selectStatement += "firstName IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "firstName LIKE '%" + escapeSqlString(firstName) + "%' AND ";
        }

        //last name filter
        if(lastName.isEmpty())
        {
            selectStatement += "lastName IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "lastName LIKE '%" + escapeSqlString(lastName) + "%' AND ";
        }

        //username filter
        if(username.isEmpty())
        {
            selectStatement += "username IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "username LIKE '%" + escapeSqlString(username) + "%' AND ";
        }

        //major filter
        if(major.isEmpty())
        {
            selectStatement += "major IS NOT NULL AND ";
        }
        else
        {
            selectStatement += "major = '" + escapeSqlString(major) + "' AND ";
        }

        //min gpa filter
        if(minGpa.isEmpty())
        {
            selectStatement += "gpa >= 0 AND ";
        }
        else
        {
            selectStatement += "gpa >= " + minGpa + " AND ";
        }

        //max gpa filter
        if(maxGpa.isEmpty())
        {
            selectStatement += "gpa <= 4.0;";
        }
        else
        {
            selectStatement += "gpa <= " + maxGpa + ";";
        }

        //execute the select statement
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(selectStatement, null);

        //loop through all matching students
        if(cursor.moveToFirst())
        {
            do
            {
                String f = cursor.getString(0);
                String l = cursor.getString(1);
                String u = cursor.getString(2);
                String e = cursor.getString(3);
                int a = cursor.getInt(4);
                double g = cursor.getDouble(5);
                String m = cursor.getString(6);

                //create a student object
                Student s = new Student(f, l, u, e, a, g, m);

                listOfStudents.add(s);
            }
            while(cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return listOfStudents;
    }

    //replace single quotes so text can safely be used in concatenated sql
    private String escapeSqlString(String value)
    {
        return value.replace("'", "''");
    }
}