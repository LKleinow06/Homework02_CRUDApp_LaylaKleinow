package com.example.homework02_crudapp_laylakleinow;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: allows the admin to add new students to database

public class AddStudent extends AppCompatActivity
{
    //gui components
    EditText et_j_firstName;
    EditText et_j_lastName;
    EditText et_j_username;
    EditText et_j_email;
    EditText et_j_age;
    EditText et_j_gpa;

    Spinner sp_j_major;

    Button btn_j_save;
    Button btn_j_back;

    //database helper
    DatabaseHelper db;

    //major data
    ArrayList<String> listOfMajors;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        //connect gui components
        et_j_firstName = findViewById(R.id.et_v_addStudent_firstName);
        et_j_lastName = findViewById(R.id.et_v_addStudent_lastName);
        et_j_username = findViewById(R.id.et_v_addStudent_username);
        et_j_email = findViewById(R.id.et_v_addStudent_email);
        et_j_age = findViewById(R.id.et_v_addStudent_age);
        et_j_gpa = findViewById(R.id.et_v_addStudent_gpa);

        sp_j_major = findViewById(R.id.sp_v_addStudent_major);

        btn_j_save = findViewById(R.id.btn_v_addStudent_save);
        btn_j_back = findViewById(R.id.btn_v_addStudent_back);

        //create database helper
        db = new DatabaseHelper(this);

        //populate the major spinner
        fillMajorSpinner();

        //setup button click events
        setButtonClickListeners();
    }

    //get majors from the database and populate the spinner
    private void fillMajorSpinner()
    {
        listOfMajors = db.getAllMajorNames();

        //add a default selection
        listOfMajors.add(0, "Select Major");

        ArrayAdapter<String> majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listOfMajors);

        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_major.setAdapter(majorAdapter);
    }

    //setup button click listeners
    private void setButtonClickListeners()
    {
        //save student button
        btn_j_save.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                addStudent();
            }
        });

        //back button
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //return to the previous activity
                finish();
            }
        });
    }

    //validate student info and add the student to the database
    private void addStudent()
    {
        //get info entered by the admin
        String firstName = et_j_firstName.getText().toString().trim();
        String lastName = et_j_lastName.getText().toString().trim();
        String username = et_j_username.getText().toString().trim();
        String email = et_j_email.getText().toString().trim();
        String ageText = et_j_age.getText().toString().trim();
        String gpaText = et_j_gpa.getText().toString().trim();

        //make sure all fields are completed
        if(firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || email.isEmpty() || ageText.isEmpty() || gpaText.isEmpty())
        {
            Toast.makeText(this, "Complete all fields", Toast.LENGTH_SHORT).show();

            return;
        }

        //make sure a major was selected
        if(sp_j_major.getSelectedItemPosition() == 0)
        {
            Toast.makeText(this, "Select a Major", Toast.LENGTH_SHORT).show();

            return;
        }

        //convert age and gpa into numeric values
        int age = Integer.parseInt(ageText);
        double gpa = Double.parseDouble(gpaText);

        //make sure age is greater than zero
        if(age <= 0)
        {
            Toast.makeText(this, "Age must be greater than zero", Toast.LENGTH_SHORT).show();

            return;
        }

        //make sure gpa is between 0.0 and 4.0
        if(gpa < 0.0 || gpa > 4.0)
        {
            Toast.makeText(this, "GPA must be between 0.0 and 4.0", Toast.LENGTH_SHORT).show();

            return;
        }

        //get the selected major
        String major = sp_j_major.getSelectedItem().toString();

        //create a new student object
        Student s = new Student(firstName, lastName, username, email, age, gpa, major);

        //attempt to add the student to the database
        boolean success = db.addStudentToDB(s);

        if(success)
        {
            Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show();

            //clear all fields after successful insertion
            clearTextBoxes();
        }
        else
        {
            Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
        }
    }

    //clear all input fields
    private void clearTextBoxes()
    {
        et_j_firstName.setText("");
        et_j_lastName.setText("");
        et_j_username.setText("");
        et_j_email.setText("");
        et_j_age.setText("");
        et_j_gpa.setText("");

        //reset spinner to its default selection
        sp_j_major.setSelection(0);
    }
}