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
//Desc: allows admin to update student info

public class UpdateStudent extends AppCompatActivity
{
    //gui
    EditText et_j_firstName;
    EditText et_j_lastName;
    EditText et_j_username;
    EditText et_j_email;
    EditText et_j_age;
    EditText et_j_gpa;

    Spinner sp_j_major;

    Button btn_j_save;
    Button btn_j_cancel;

    //database
    DatabaseHelper db;

    //student info
    String studentUsername;
    Student selectedStudent;

    //major data
    ArrayList<String> listOfMajors;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_student);

        //cnnect to gui
        et_j_firstName = findViewById(R.id.et_v_update_firstName);
        et_j_lastName = findViewById(R.id.et_v_update_lastName);
        et_j_username = findViewById(R.id.et_v_update_username);
        et_j_email = findViewById(R.id.et_v_update_email);
        et_j_age = findViewById(R.id.et_v_update_age);
        et_j_gpa = findViewById(R.id.et_v_update_gpa);

        sp_j_major = findViewById(R.id.sp_v_update_major);

        btn_j_save = findViewById(R.id.btn_v_update_save);
        btn_j_cancel = findViewById(R.id.btn_v_update_cancel);

        //create database helper
        db = new DatabaseHelper(this);

        //receive the student's username
        studentUsername = getIntent().getStringExtra("studentUsername");

        //populate major spinner
        fillMajorSpinner();

        //load existing student info
        fillEditTextsWithStudentData();

        setButtonClickListeners();
    }

    //populate spinner with database majors
    private void fillMajorSpinner()
    {
        listOfMajors = db.getAllMajorNames();

        listOfMajors.add(0, "Select Major");

        ArrayAdapter<String> majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listOfMajors);

        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_major.setAdapter(majorAdapter);
    }

    //load the existing student info
    private void fillEditTextsWithStudentData()
    {
        selectedStudent = db.getStudentGivenUsername(studentUsername);

        if(selectedStudent == null)
        {
            Toast.makeText(this, "Student could not be found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        et_j_firstName.setText(selectedStudent.getFirstName());
        et_j_lastName.setText(selectedStudent.getLastName());
        et_j_username.setText(selectedStudent.getUsername());
        et_j_email.setText(selectedStudent.getEmail());
        et_j_age.setText(String.valueOf(selectedStudent.getAge()));
        et_j_gpa.setText(String.valueOf(selectedStudent.getGpa()));

        //select the student's current major
        int majorPosition = listOfMajors.indexOf(selectedStudent.getMajor());

        if(majorPosition >= 0)
        {
            sp_j_major.setSelection(majorPosition + 1);
        }
    }

    private void setButtonClickListeners()
    {
        //save changes button
        btn_j_save.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                updateStudent();
            }
        });

        //cancel button
        btn_j_cancel.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                finish();
            }
        });
    }

    //validate and update student info
    private void updateStudent()
    {
        String firstName = et_j_firstName.getText().toString().trim();
        String lastName = et_j_lastName.getText().toString().trim();
        String email = et_j_email.getText().toString().trim();
        String ageText = et_j_age.getText().toString().trim();
        String gpaText = et_j_gpa.getText().toString().trim();

        if(firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || ageText.isEmpty() || gpaText.isEmpty())
        {
            Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if(sp_j_major.getSelectedItemPosition() == 0)
        {
            Toast.makeText(this, "Please select a major", Toast.LENGTH_SHORT).show();
            return;
        }

        int age;
        double gpa;

        try
        {
            age = Integer.parseInt(ageText);
            gpa = Double.parseDouble(gpaText);
        }
        catch(NumberFormatException e)
        {
            Toast.makeText(this, "Please enter valid age and GPA values", Toast.LENGTH_SHORT).show();
            return;
        }

        if(age <= 0)
        {
            Toast.makeText(this, "Age must be greater than zero", Toast.LENGTH_SHORT).show();
            return;
        }

        if(gpa < 0.0 || gpa > 4.0)
        {
            Toast.makeText(this, "GPA must be between 0.0 and 4.0", Toast.LENGTH_SHORT).show();
            return;
        }

        //get selected major
        String major = sp_j_major.getSelectedItem().toString();

        //create an updated student object
        Student s = new Student(firstName, lastName, studentUsername, email, age, gpa, major);

        //update the database
        db.updateStudent(s);

        Toast.makeText(this, "Student updated successfully", Toast.LENGTH_SHORT).show();

        //return to the details screen
        finish();
    }
}