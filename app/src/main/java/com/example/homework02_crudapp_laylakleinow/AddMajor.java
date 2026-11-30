package com.example.homework02_crudapp_laylakleinow;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: allows admin to add and view majors

public class AddMajor extends AppCompatActivity
{
    //gui
    EditText et_j_majorName;
    EditText et_j_majorPrefix;

    Button btn_j_addMajor;
    Button btn_j_back;

    ListView lv_j_majorList;

    // Database
    DatabaseHelper db;

    //major data
    ArrayList<Major> listOfMajors;
    ArrayAdapter<Major> majorAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_major);

        //connect to gui
        et_j_majorName = findViewById(R.id.et_v_major_name);
        et_j_majorPrefix = findViewById(R.id.et_v_major_prefix);

        btn_j_addMajor = findViewById(R.id.btn_v_major_add);
        btn_j_back = findViewById(R.id.btn_v_major_back);

        lv_j_majorList = findViewById(R.id.lv_v_major_list);

        //create database helper
        db = new DatabaseHelper(this);

        //display existing majors
        fillListView();

        //setup button events
        setButtonClickListeners();
    }

    //get majors and display them in the listview
    private void fillListView()
    {
        listOfMajors = db.getAllMajors();

        majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listOfMajors);

        lv_j_majorList.setAdapter(majorAdapter);
    }

    //setup button click events
    private void setButtonClickListeners()
    {
        //add major button
        btn_j_addMajor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                addMajor();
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

    //validate and add a major
    private void addMajor()
    {
        String majorName = et_j_majorName.getText().toString().trim();
        String majorPrefix = et_j_majorPrefix.getText().toString().trim().toUpperCase();

        if(majorName.isEmpty() || majorPrefix.isEmpty())
        {
            Toast.makeText(this, "Please enter a major name and prefix.", Toast.LENGTH_SHORT).show();
            return;
        }

        //create a major object
        Major m = new Major(0, majorName, majorPrefix);

        //add major to the database
        boolean success = db.addMajorToDB(m);

        if(success)
        {
            Toast.makeText(this, "Major added successfully.", Toast.LENGTH_SHORT).show();

            //clear input fields
            et_j_majorName.setText("");
            et_j_majorPrefix.setText("");

            //refresh listview
            fillListView();
        }
        else
        {
            Toast.makeText(this, "This major name or prefix already exists.", Toast.LENGTH_SHORT).show();
        }
    }
}