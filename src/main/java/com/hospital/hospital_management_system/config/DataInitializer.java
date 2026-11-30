
package com.hospital.hospital_management_system.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.hospital.hospital_management_system.entity.Patient;
import com.hospital.hospital_management_system.repository.PatientRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PatientRepository patientRepository;

    public DataInitializer(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) {

        List<Patient> existingPatients = patientRepository.findAll();

        List<Patient> samplePatients = List.of(
            createPatient("Ananya Rao", 28, "Female", 0, "Asthma", "Dr. Priya"),
            createPatient("Vikram Singh", 42, "Male", 1, "Heart Disease", "Dr. Sharma"),
            createPatient("Meera Nair", 35, "Female", 2, "Allergy", "Dr. Priya"),
            createPatient("Rohan Das", 19, "Male", 3, "Infection", "Dr. Kumar"),
            createPatient("Divya Shetty", 31, "Female", 4, "Migraine", "Dr. Mehta"),
            createPatient("Amit Verma", 50, "Male", 5, "Diabetes", "Dr. Sharma"),
            createPatient("Kavya Rao", 24, "Female", 1, "Fever", "Dr. Kumar"),
            createPatient("Sanjay Patel", 60, "Male", 2, "Blood Pressure", "Dr. Mehta"),
            createPatient("Neha Joshi", 27, "Female", 0, "Thyroid", "Dr. Priya"),
            createPatient("Aditya Kumar", 38, "Male", 3, "Arthritis", "Dr. Sharma"),
            createPatient("Pooja Reddy", 33, "Female", 2, "Skin Infection", "Dr. Kumar"),
            createPatient("Manoj Rao", 46, "Male", 4, "Kidney Stones", "Dr. Mehta"),
            createPatient("Isha Kapoor", 21, "Female", 1, "Cold", "Dr. Priya"),
            createPatient("Nikhil Jain", 55, "Male", 5, "Back Pain", "Dr. Sharma"),
            createPatient("Sonia Das", 29, "Female", 3, "Gastritis", "Dr. Kumar")
        );

        int added = 0;

        for (Patient patient : samplePatients) {

            boolean alreadyExists = existingPatients.stream()
                .anyMatch(existing ->
                    existing.getPatientName().equalsIgnoreCase(
                        patient.getPatientName()
                    )
                );

            if (!alreadyExists) {
                patientRepository.save(patient);
                added++;
            }
        }

        System.out.println(added + " additional sample patients added.");
    }

    private Patient createPatient(
            String name,
            int age,
            String gender,
            int daysAgo,
            String ailment,
            String doctor) {

        Patient patient = new Patient();

        patient.setPatientName(name);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setAdmissionDate(LocalDate.now().minusDays(daysAgo));
        patient.setAilment(ailment);
        patient.setAssignedDoctor(doctor);

        return patient;
    }
}
