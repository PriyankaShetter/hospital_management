
package com.hospital.hospital_management_system.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.hospital_management_system.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

    // Find patients admitted between two dates
    List<Patient> findByAdmissionDateBetween(
            LocalDate start, LocalDate end);

    // Search patients by ailment
    List<Patient> findByAilmentContainingIgnoreCase(String ailment);

    // Search patients by assigned doctor
    List<Patient> findByAssignedDoctorIgnoreCase(String doctor);
}
