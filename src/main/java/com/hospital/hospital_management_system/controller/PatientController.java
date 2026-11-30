
package com.hospital.hospital_management_system.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.hospital_management_system.entity.Patient;
import com.hospital.hospital_management_system.service.PatientService;

@RestController
@RequestMapping("/api/v1/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Add a new patient
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {
        Patient savedPatient = patientService.addPatient(patient);
        return new ResponseEntity<>(savedPatient, HttpStatus.CREATED);
    }

    // Get all patients
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    // Get patient by ID
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Integer id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    // Update patient
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(
            @PathVariable Integer id,
            @RequestBody Patient patient) {

        return ResponseEntity.ok(patientService.updatePatient(id, patient));
    }

    // Delete patient
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Integer id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // Report: Patients admitted between dates
    @GetMapping("/reports/admissions")
    public ResponseEntity<List<Patient>> getPatientsByAdmissionDate(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return ResponseEntity.ok(
                patientService.getPatientsByAdmissionDate(start, end));
    }

    // Report: Patients by ailment
    @GetMapping("/reports/ailment")
    public ResponseEntity<List<Patient>> getPatientsByAilment(
            @RequestParam String ailment) {

        return ResponseEntity.ok(
                patientService.getPatientsByAilment(ailment));
    }

    // Report: Patients by doctor
    @GetMapping("/reports/doctor")
    public ResponseEntity<List<Patient>> getPatientsByDoctor(
            @RequestParam String doctor) {

        return ResponseEntity.ok(
                patientService.getPatientsByDoctor(doctor));
    }
}
