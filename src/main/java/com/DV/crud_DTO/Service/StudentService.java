package com.DV.crud_DTO.Service;
import com.DV.crud_DTO.DTO.RequestDTO;
import com.DV.crud_DTO.DTO.ResponceDTO;
import com.DV.crud_DTO.DTO.UpdateStudentReqDTO;
import com.DV.crud_DTO.DTO.UpdateStudentResDTO;
import com.DV.crud_DTO.Entity.Student;
import com.DV.crud_DTO.exception.DuplicateResourceException;
import com.DV.crud_DTO.exception.ResNotFoundException;
import com.DV.crud_DTO.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;


@Service
public class StudentService {
    @Autowired
    StudentRepo repo;


    public ResponceDTO createStudent(RequestDTO requestDTO){
        Student student=MapToEntity(requestDTO);
        if(emailExit(student)){
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " are already exit");
        }
        Student std=repo.save(student);


        return mapToDto(std);
    }


    public ResponceDTO getStudent(Long id){
        Student StudentRes=repo.findById(id).orElseThrow(() ->
                new ResNotFoundException("Student with id " + id + " not found"));

        return mapToDto(StudentRes);
    }


    public UpdateStudentResDTO updateStudent(Long id, UpdateStudentReqDTO updateStudentReqDTO){
        Optional<Student> existingStudent = repo.findById(id);

        if (existingStudent.isEmpty()) {
            return null;
        }

        Student s=existingStudent.get();

        s.setName(updateStudentReqDTO.getName());
        s.setAge(updateStudentReqDTO.getAge());
        s.setRoll(updateStudentReqDTO.getRoll());
        s.setUpdatedAt(LocalDateTime.now());
        Student savedStudent=repo.save(s);
        return mapToUpdateDto(savedStudent);
    }


    private Student MapToEntity(RequestDTO requestDTO){
        Student student=new Student();
        student.setName(requestDTO.getName());
        student.setRoll(requestDTO.getRoll());
        student.setAge(requestDTO.getAge());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        return student;
    }


    private ResponceDTO mapToDto(Student student){
        ResponceDTO res=new ResponceDTO();
        res.setName(student.getName());
        res.setAge(student.getAge());
        res.setMessage("student save done ho gaya");
        res.setSubject(student.getSubject());
        res.setId(student.getId());

        res.setCreatedAt(student.getCreatedAt());
        res.setUpdatedAt(student.getUpdatedAt());

        return res;
    }



    private UpdateStudentResDTO mapToUpdateDto(Student student) {
        UpdateStudentResDTO responseDto = new UpdateStudentResDTO();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student updated successfully");
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }


    private boolean emailExit(Student student){
        return repo.existsByEmail(student.getEmail());
    }
}
