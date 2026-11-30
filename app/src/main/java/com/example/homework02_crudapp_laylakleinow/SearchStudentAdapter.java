package com.example.homework02_crudapp_laylakleinow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: custom adapter for displaying filtered student searches

public class SearchStudentAdapter extends BaseAdapter
{
    //context and student data
    Context context;
    ArrayList<Student> listOfStudents;

    //constructor
    public SearchStudentAdapter(Context c, ArrayList<Student> students)
    {
        context = c;
        listOfStudents = students;
    }

    //return the number of search results
    @Override
    public int getCount()
    {
        return listOfStudents.size();
    }

    //return the student at a given position
    @Override
    public Object getItem(int i)
    {
        return listOfStudents.get(i);
    }

    //return the position of the student
    @Override
    public long getItemId(int i)
    {
        return i;
    }

    //build each search result row
    @Override
    public View getView(int i, View view, ViewGroup viewGroup)
    {
        if(view == null)
        {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            view = inflater.inflate(R.layout.search_student_cell, viewGroup, false);
        }

        //connect to the custom cell GUI
        TextView firstName = view.findViewById(R.id.tv_v_searchCell_firstName);
        TextView lastName = view.findViewById(R.id.tv_v_searchCell_lastName);
        TextView username = view.findViewById(R.id.tv_v_searchCell_username);
        TextView email = view.findViewById(R.id.tv_v_searchCell_email);
        TextView age = view.findViewById(R.id.tv_v_searchCell_age);
        TextView gpa = view.findViewById(R.id.tv_v_searchCell_gpa);
        TextView major = view.findViewById(R.id.tv_v_searchCell_major);

        //get the student at the current position
        Student s = listOfStudents.get(i);

        //display all student information
        firstName.setText("First Name: " + s.getFirstName());
        lastName.setText("Last Name: " + s.getLastName());
        username.setText("Username: " + s.getUsername());
        email.setText("Email: " + s.getEmail());
        age.setText("Age: " + s.getAge());
        gpa.setText("GPA: " + s.getGpa());
        major.setText("Major: " + s.getMajor());

        return view;
    }
}