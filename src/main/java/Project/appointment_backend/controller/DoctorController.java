package Project.appointment_backend.controller;

import Project.appointment_backend.dto.*;
import Project.appointment_backend.service.DoctorService;
import Project.appointment_backend.service.PatientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/doctor")

public class DoctorController {
    private final DoctorService doctorService;
    @PostMapping
    public ResponseEntity<DoctorDto> addDoctor(@Valid @RequestBody CreateDoctorDto createDoctorDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addDoctor(createDoctorDto));
    }
    @GetMapping("/directory")
    public ResponseEntity<List<DoctorDirectoryDto>> getDoctorDirectory() {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.getDoctorDirectory());
    }
    @GetMapping
    public ResponseEntity<List<DoctorDto>> getAllDoctors() {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.getAllDoctors());
    }
    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.getDoctorById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteUserById(@PathVariable int id){
        doctorService.deleteDoctorById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PatchMapping("/{id}")
    public ResponseEntity<DoctorDto> patchDoctor(@PathVariable int id, @Valid @RequestBody CreateDoctorDto patchDoctorDto) {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.patchDoctor(id,patchDoctorDto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<DoctorDto> updateDoctor(@PathVariable int id, @Valid @RequestBody CreateDoctorDto updateDoctorDto) {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.updateDoctor(id,updateDoctorDto));
    }
}
