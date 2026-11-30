
package com.hospital.hospital_management_system.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.hospital_management_system.entity.Patient;
import com.hospital.hospital_management_system.repository.PatientRepository;
import com.hospital.hospital_management_system.exception.PatientNotFoundException;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Add a new patient
    @Override
    public Patient addPatient(Patient patient) {
        validatePatient(patient);
        return patientRepository.save(patient);
    }

    // Get all patients
    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Get patient by ID
    @Override
    public Patient getPatientById(Integer id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                    new PatientNotFoundException(
                        "Patient not found with ID: " + id));
    }

    // Update patient
    @Override
    public Patient updatePatient(Integer id, Patient patient) {
        Patient existingPatient = getPatientById(id);

        validatePatient(patient);

        existingPatient.setPatientName(patient.getPatientName());
        existingPatient.setAge(patient.getAge());
        existingPatient.setGender(patient.getGender());
        existingPatient.setAdmissionDate(patient.getAdmissionDate());
        existingPatient.setAilment(patient.getAilment());
        existingPatient.setAssignedDoctor(patient.getAssignedDoctor());

        return patientRepository.save(existingPatient);
    }

    // Delete patient
    @Override
    public void deletePatient(Integer id) {
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }

    // Find patients by admission date
    @Override
    public List<Patient> getPatientsByAdmissionDate(
            LocalDate start, LocalDate end) {

        if (start == null || end == null || start.isAfter(end)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        return patientRepository.findByAdmissionDateBetween(start, end);
    }

    // Find patients by ailment
    @Override
    public List<Patient> getPatientsByAilment(String ailment) {
        if (ailment == null || ailment.isBlank()) {
            throw new IllegalArgumentException("Ailment is required");
        }

        return patientRepository.findByAilmentContainingIgnoreCase(ailment);
    }

    // Find patients by doctor
    @Override
    public List<Patient> getPatientsByDoctor(String doctor) {
        if (doctor == null || doctor.isBlank()) {
            throw new IllegalArgumentException("Doctor name is required");
        }

        return patientRepository.findByAssignedDoctorIgnoreCase(doctor);
    }

    // Validate patient details
    private void validatePatient(Patient patient) {

        if (patient == null) {
            throw new IllegalArgumentException(
                    "Patient details are required");
        }

        if (patient.getPatientName() == null ||
                patient.getPatientName().isBlank()) {
            throw new IllegalArgumentException(
                    "Patient name is required");
        }

        if (patient.getAge() == null ||
                patient.getAge() < 0 || patient.getAge() > 120) {
            throw new IllegalArgumentException(
                    "Age must be between 0 and 120");
        }

        if (patient.getGender() == null ||
                patient.getGender().isBlank()) {
            throw new IllegalArgumentException(
                    "Gender is required");
        }

        if (patient.getAdmissionDate() == null) {
            throw new IllegalArgumentException(
                    "Admission date is required");
        }

        if (patient.getAilment() == null ||
                patient.getAilment().isBlank()) {
            throw new IllegalArgumentException(
                    "Ailment is required");
        }

        if (patient.getAssignedDoctor() == null ||
                patient.getAssignedDoctor().isBlank()) {
            throw new IllegalArgumentException(
                    "Assigned doctor is required");
        }
    }
}
