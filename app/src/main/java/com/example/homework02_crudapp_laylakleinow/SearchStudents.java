package com.example.homework02_crudapp_laylakleinow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: search up students

public class SearchStudents extends AppCompatActivity
{
    //gui
    EditText et_j_firstName;
    EditText et_j_lastName;
    EditText et_j_username;
    EditText et_j_minGpa;
    EditText et_j_maxGpa;

    Spinner sp_j_major;

    Button btn_j_search;
    Button btn_j_clear;
    Button btn_j_back;

    ListView lv_j_results;

    //database
    DatabaseHelper db;

    //student and major data
    ArrayList<Student> listOfStudents;
    ArrayList<String> listOfMajors;

    SearchStudentAdapter searchAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_students);

        //connect to gui
        et_j_firstName = findViewById(R.id.et_v_search_firstName);
        et_j_lastName = findViewById(R.id.et_v_search_lastName);
        et_j_username = findViewById(R.id.et_v_search_username);
        et_j_minGpa = findViewById(R.id.et_v_search_minGpa);
        et_j_maxGpa = findViewById(R.id.et_v_search_maxGpa);

        sp_j_major = findViewById(R.id.sp_v_search_major);

        btn_j_search = findViewById(R.id.btn_v_search_search);
        btn_j_clear = findViewById(R.id.btn_v_search_clear);
        btn_j_back = findViewById(R.id.btn_v_search_back);

        lv_j_results = findViewById(R.id.lv_v_search_results);

        //create database helper
        db = new DatabaseHelper(this);

        //populate major spinner
        fillMajorSpinner();

        //initialize search results
        listOfStudents = new ArrayList<>();

        searchAdapter = new SearchStudentAdapter(this, listOfStudents);

        lv_j_results.setAdapter(searchAdapter);

        //setup button and listview events
        setButtonClickListeners();
        setListViewClickListener();
    }

    //populate the major spinner
    private void fillMajorSpinner()
    {
        listOfMajors = db.getAllMajorNames();

        //add an option to search all majors
        listOfMajors.add(0, "All Majors");

        ArrayAdapter<String> majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listOfMajors);

        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_major.setAdapter(majorAdapter);
    }

    //setup button click events
    private void setButtonClickListeners()
    {
        //search button
        btn_j_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                searchStudents();
            }
        });

        //clear filters button
        btn_j_clear.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                clearFilters();
            }
        });

        //back button
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                finish();
            }
        });
    }

    //search the database using the entered filters
    private void searchStudents()
    {
        String firstName = et_j_firstName.getText().toString().trim();
        String lastName = et_j_lastName.getText().toString().trim();
        String username = et_j_username.getText().toString().trim();
        String minGpa = et_j_minGpa.getText().toString().trim();
        String maxGpa = et_j_maxGpa.getText().toString().trim();

        //check if gpa values are valid
        double minimumGpa = 0.0;
        double maximumGpa = 4.0;

        //convert minimum gpa
        if(!minGpa.isEmpty())
        {
            minimumGpa = Double.parseDouble(minGpa);
        }

        //concert max gpa
        if(!maxGpa.isEmpty())
        {
            maximumGpa = Double.parseDouble(maxGpa);
        }

        if(minimumGpa < 0.0 || minimumGpa > 4.0 || maximumGpa < 0.0 || maximumGpa > 4.0)
        {
            Toast.makeText(this, "GPA must be between 0.0 and 4.0", Toast.LENGTH_SHORT).show();
            return;
        }

        //make sure min gpa is not greater than max gpa
        if(minimumGpa > maximumGpa)
        {
            Toast.makeText(this, "Min GPA cannot be greater than max GPA", Toast.LENGTH_SHORT).show();
            return;
        }

        //get the selected major
        String major = "";

        if(sp_j_major.getSelectedItemPosition() > 0)
        {
            major = sp_j_major.getSelectedItem().toString();
        }

        //get matching students from the database
        listOfStudents = db.findStudentsGivenCriteria(firstName, lastName, username, major, minGpa, maxGpa);

        //update the adapter with the search results
        searchAdapter = new SearchStudentAdapter(this, listOfStudents);

        lv_j_results.setAdapter(searchAdapter);

        if(listOfStudents.size() == 0)
        {
            Toast.makeText(this, "No matching students found", Toast.LENGTH_SHORT).show();
        }
        else
        {
            Toast.makeText(this, listOfStudents.size() + " student(s) found", Toast.LENGTH_SHORT).show();
        }
    }

    //clear all search filters
    private void clearFilters()
    {
        et_j_firstName.setText("");
        et_j_lastName.setText("");
        et_j_username.setText("");
        et_j_minGpa.setText("");
        et_j_maxGpa.setText("");

        sp_j_major.setSelection(0);

        listOfStudents.clear();
        searchAdapter.notifyDataSetChanged();
    }

    //open the details screen when a search result is clicked
    private void setListViewClickListener()
    {
        lv_j_results.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id)
            {
                Student selectedStudent = listOfStudents.get(position);

                Intent intent = new Intent(SearchStudents.this, StudentDetails.class);

                intent.putExtra("studentUsername", selectedStudent.getUsername());

                startActivity(intent);
            }
        });
    }
}