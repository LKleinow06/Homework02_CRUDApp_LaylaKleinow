package com.example.homework02_crudapp_laylakleinow;

//Name: Layla Kleinow
//Date: 11-29-26
//Desc: major object containing major info

public class Major
{
    private int majorId;
    private String majorName;
    private String majorPrefix;

    //default constructor
    public Major()
    {

    }

    //overloaded constructor
    public Major(int id, String name, String prefix)
    {
        majorId = id;
        majorName = name;
        majorPrefix = prefix;
    }

    public int getMajorId()
    {
        return majorId;
    }

    public void setMajorId(int majorId)
    {
        this.majorId = majorId;
    }

    public String getMajorName()
    {
        return majorName;
    }

    public void setMajorName(String majorName)
    {
        this.majorName = majorName;
    }

    public String getMajorPrefix()
    {
        return majorPrefix;
    }

    public void setMajorPrefix(String majorPrefix)
    {
        this.majorPrefix = majorPrefix;
    }

    @Override
    public String toString()
    {
        return majorName + " (" + majorPrefix + ")";
    }
}