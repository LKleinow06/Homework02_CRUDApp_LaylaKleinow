package com.example.homework02_crudapp_laylakleinow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: displays all info about a student

public class StudentDetails extends AppCompatActivity
{
    //gui
    TextView tv_j_firstName;
    TextView tv_j_lastName;
    TextView tv_j_username;
    TextView tv_j_email;
    TextView tv_j_age;
    TextView tv_j_gpa;
    TextView tv_j_major;

    Button btn_j_update;
    Button btn_j_back;

    //database
    DatabaseHelper db;

    //selected student
    String studentUsername;
    Student selectedStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_details);

        tv_j_firstName = findViewById(R.id.tv_v_details_firstName);
        tv_j_lastName = findViewById(R.id.tv_v_details_lastName);
        tv_j_username = findViewById(R.id.tv_v_details_username);
        tv_j_email = findViewById(R.id.tv_v_details_email);
        tv_j_age = findViewById(R.id.tv_v_details_age);
        tv_j_gpa = findViewById(R.id.tv_v_details_gpa);
        tv_j_major = findViewById(R.id.tv_v_details_major);

        btn_j_update = findViewById(R.id.btn_v_details_update);
        btn_j_back = findViewById(R.id.btn_v_details_back);

        //create database helper
        db = new DatabaseHelper(this);

        //receive the selected student's username
        studentUsername = getIntent().getStringExtra("studentUsername");

        fillStudentDetails();

        setButtonClickListeners();
    }

    //refresh the details when returning from update screen
    @Override
    protected void onResume()
    {
        super.onResume();

        if(db != null && studentUsername != null)
        {
            fillStudentDetails();
        }
    }

    //get student info from the database
    private void fillStudentDetails()
    {
        selectedStudent = db.getStudentGivenUsername(studentUsername);

        if(selectedStudent == null)
        {
            Toast.makeText(this, "Student could not be found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        //display student info
        tv_j_firstName.setText("First Name: " + selectedStudent.getFirstName());

        tv_j_lastName.setText("Last Name: " + selectedStudent.getLastName());

        tv_j_username.setText("Username: " + selectedStudent.getUsername());

        tv_j_email.setText("Email: " + selectedStudent.getEmail());

        tv_j_age.setText("Age: " + selectedStudent.getAge());

        tv_j_gpa.setText("GPA: " + selectedStudent.getGpa());

        tv_j_major.setText("Major: " + selectedStudent.getMajor());
    }

    //setup button click events
    private void setButtonClickListeners()
    {
        //update student button
        btn_j_update.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(StudentDetails.this, UpdateStudent.class);

                intent.putExtra("studentUsername", studentUsername);

                startActivity(intent);
            }
        });

        //back to main button
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                finish();
            }
        });
    }
}