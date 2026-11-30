
package com.hospital.hospital_management_system.service;

import java.time.LocalDate;
import java.util.List;

import com.hospital.hospital_management_system.entity.Patient;

public interface PatientService {

    // Add a new patient
    Patient addPatient(Patient patient);

    // Get all patients
    List<Patient> getAllPatients();

    // Get patient by ID
    Patient getPatientById(Integer id);

    // Update patient details
    Patient updatePatient(Integer id, Patient patient);

    // Delete patient
    void deletePatient(Integer id);

    // Find patients admitted between dates
    List<Patient> getPatientsByAdmissionDate(
            LocalDate start, LocalDate end);

    // Find patients by ailment
    List<Patient> getPatientsByAilment(String ailment);

    // Find patients by doctor
    List<Patient> getPatientsByDoctor(String doctor);
}
