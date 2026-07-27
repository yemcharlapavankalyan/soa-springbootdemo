package com.klef.soa.service;

import com.klef.soa.entity.Patient;
import java.util.List;
public interface PatientService {
	
	Patient addPatient(Patient patient);
	List<Patient> displayAllPatient();
	Patient updatePatient(Patient p);
	Patient displayPatientById(Long id);
	String deletePatientById(Long id);
	List<Patient> displayPatientsByGender(String gender);
	Long displayPatientCount();
	
}
