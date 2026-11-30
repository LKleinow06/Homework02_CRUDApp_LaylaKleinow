package com.example.homework02_crudapp_laylakleinow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: main screen displaying all students and app nav

public class MainActivity extends AppCompatActivity
{
    //database
    DatabaseHelper dbHelper;

    //gui
    Button btn_j_addStudent;
    Button btn_j_search;
    Button btn_j_addMajor;
    ListView lv_j_students;

    //student data
    ArrayList<Student> listOfStudents;
    StudentAdapter studentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //connect to gui
        btn_j_addStudent = findViewById(R.id.btn_v_main_addStudent);
        btn_j_search = findViewById(R.id.btn_v_main_search);
        btn_j_addMajor = findViewById(R.id.btn_v_main_addMajor);
        lv_j_students = findViewById(R.id.lv_v_main_students);

        //create database helper
        dbHelper = new DatabaseHelper(this);

        //load the student listview
        fillListView();

        //setup button and listview events
        setButtonClickListeners();
        setListViewClickListener();
    }

    //refresh the student list whenever the main screen appears
    @Override
    protected void onResume()
    {
        super.onResume();

        if(dbHelper != null && lv_j_students != null)
        {
            fillListView();
        }
    }

    //retrieve students and display them in the listview
    private void fillListView()
    {
        listOfStudents = dbHelper.getAllStudents();

        studentAdapter = new StudentAdapter(this, listOfStudents, dbHelper);

        lv_j_students.setAdapter(studentAdapter);
    }

    //setup button click events
    private void setButtonClickListeners()
    {
        //add student button
        btn_j_addStudent.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, AddStudent.class));
            }
        });

        //search students button
        btn_j_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, SearchStudents.class));
            }
        });

        //add major button
        btn_j_addMajor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, AddMajor.class));
            }
        });
    }

    //setup regular listview click event
    private void setListViewClickListener()
    {
        lv_j_students.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id)
            {
                Student selectedStudent = listOfStudents.get(position);

                //send the selected student's username to the details screen
                Intent intent = new Intent(MainActivity.this, StudentDetails.class);

                intent.putExtra("studentUsername", selectedStudent.getUsername());

                startActivity(intent);
            }
        });
    }
}