package Dao;

import Helper.DBconfig;
import Helper.DBconnect;
import Helper.QueryBuilder;
import model.Student;


import javax.management.Query;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StudentDaoImplement implements StudentDao {

    @Override
    public boolean createStudent(String name, int age) {
        HashMap<String, String> std = new HashMap<>();

        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").insert(std).getQuery();

        int effectedRows = 0;

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            effectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query error");
        }

        return effectedRows>0;
    }

    @Override
    public Student getStudentById(int id) {
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").select().where("id", "=", String.valueOf(id)).getQuery();

        String name = "";
        int age=0;

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                name = rs.getString("name");
                age = rs.getInt("age");
            }

        } catch (SQLException e) {
            System.out.println("Query error");
        }

        return new Student(name, id, age);

    }

    @Override
    public boolean updateStudent(int id, String name, int age) {
        HashMap<String, String> std = new HashMap<>();

        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").update(std).where("id","=", String.valueOf(id)).getQuery();

        int effectedRows = 0;

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            effectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query error");
        }

        return effectedRows>0;
    }

    @Override
    public boolean deleteStudent(int id) {
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").delete().where("id","=", String.valueOf(id)).getQuery();

        int effectedRows = 0;

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            effectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query error");
        }

        return effectedRows>0;
    }

    @Override
    public List<Student> getAllStudent() {
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").select().getQuery();

        List<Student> list = new ArrayList<>();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                String name = rs.getString("name");
                int age = rs.getInt("age");
                int id = rs.getInt("id");
                list.add(new Student(name, id, age));
            }

        } catch (SQLException e) {
            System.out.println("Query error");
        }

        return list;
    }
}
