package com.DV.crud_DTO.Controller;


import com.DV.crud_DTO.DTO.RequestDTO;
import com.DV.crud_DTO.DTO.ResponceDTO;
import com.DV.crud_DTO.DTO.UpdateStudentReqDTO;
import com.DV.crud_DTO.DTO.UpdateStudentResDTO;
import com.DV.crud_DTO.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService studentService;


    @PostMapping("/create")
    public ResponseEntity<ResponceDTO> create(@Valid @RequestBody RequestDTO requestDTO){
        ResponceDTO createStudent=studentService.createStudent(requestDTO);
        return ResponseEntity.ok(createStudent);
    }



    //update
    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResDTO> updateStudent(@PathVariable Long id,
                                                             @RequestBody UpdateStudentReqDTO updateStudentReqDTO) {

        UpdateStudentResDTO studentResp = studentService.updateStudent(id, updateStudentReqDTO);
        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponceDTO> getStudent(@PathVariable Long id){
        ResponceDTO StudentRes=studentService.getStudent(id);
        return ResponseEntity.ok(StudentRes);
    }
}
