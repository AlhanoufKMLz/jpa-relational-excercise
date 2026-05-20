package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.Model.Teacher;
import com.example.jparelationalexcercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;


    //BASIC CRUD
    public List<Teacher> getAllTeachers(){
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher customer){
        teacherRepository.save(customer);
    }

    public void updateTeacher(Integer id, Teacher teacher){
        Teacher oldTeacher = checkTeacher(id);

        oldTeacher.setName(teacher.getName());
        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setEmail(oldTeacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());
        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){
        Teacher teacher = checkTeacher(id);

        teacherRepository.delete(teacher);
    }

    public Teacher getTeacherDetails(Integer id){
        return checkTeacher(id);
    }

    //HELPER METHODS
    private Teacher checkTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null) throw new ApiException("Teacher not found"); //check teacher

        return teacher;
    }
}
