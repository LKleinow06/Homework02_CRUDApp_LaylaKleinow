package com.example.homework02_crudapp_laylakleinow;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: custom adapter for displaying students

public class StudentAdapter extends BaseAdapter
{
    //context and student data
    Context context;
    ArrayList<Student> listOfStudents;
    DatabaseHelper dbHelper;

    //constructor
    public StudentAdapter(Context c, ArrayList<Student> students, DatabaseHelper db)
    {
        context = c;
        listOfStudents = students;
        dbHelper = db;
    }

    //return the number of students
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

    //build each student row
    @Override
    public View getView(int i, View view, ViewGroup viewGroup)
    {
        if(view == null)
        {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            view = inflater.inflate(R.layout.student_cell, viewGroup, false);
        }

        TextView firstName = view.findViewById(R.id.tv_v_cell_firstName);
        TextView lastName = view.findViewById(R.id.tv_v_cell_lastName);
        TextView username = view.findViewById(R.id.tv_v_cell_username);
        Button deleteButton = view.findViewById(R.id.btn_v_cell_delete);

        //get the student at the current position
        Student s = listOfStudents.get(i);

        //display student information
        firstName.setText(s.getFirstName());
        lastName.setText(s.getLastName());
        username.setText(s.getUsername());

        //store the username of selected student
        String studentUsername = s.getUsername();

        //delete button click event
        deleteButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //confirm before deleting the student
                AlertDialog.Builder builder = new AlertDialog.Builder(context);

                builder.setTitle("Delete Student");

                builder.setMessage("Are you sure you want to permanently delete " + s.getFirstName() + " " + s.getLastName() + "?");

                builder.setPositiveButton("Delete",
                        new DialogInterface.OnClickListener()
                        {
                            @Override
                            public void onClick(DialogInterface dialog, int which)
                            {
                                dbHelper.deleteStudentGivenUsername(studentUsername);

                                //remove student from the arraylist
                                for(int j = 0; j < listOfStudents.size(); j++)
                                {
                                    if(listOfStudents.get(j).getUsername().equals(studentUsername))
                                    {
                                        listOfStudents.remove(j);
                                        break;
                                    }
                                }

                                notifyDataSetChanged();

                                Toast.makeText(context, "Student deleted successfully.", Toast.LENGTH_SHORT).show();
                            }
                        });

                builder.setNegativeButton("Cancel", null);

                builder.show();
            }
        });

        return view;
    }
}