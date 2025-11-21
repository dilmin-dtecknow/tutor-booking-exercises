package com.stemlink.tutor.model;

public class Student {
    private final String studentId;
    private String name;
    private String email;
    private static int totalStudents,studentCounter=1;

    public Student(String name, String email) {
        this.studentId = String.format("STU-%03d",studentCounter++);
        this.name = name;
        this.email = email;
        totalStudents++;
    }

   public String getDetails(){
       return String.format("%s, %s, %s", studentId, name, email);
   }

   public static int getTotalStudents(){
        return totalStudents;
   }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
