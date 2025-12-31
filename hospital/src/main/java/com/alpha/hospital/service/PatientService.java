package com.alpha.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alpha.hospital.entity.Patient;
import com.alpha.hospital.repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientRepo;
	
	public void savePatient(Patient p) {
		 patientRepo.save(p);
	}

	public Patient findPatientById(int id) {
		Patient p=patientRepo.findById(id).get();
		return p;
	}
   
	public void updatePatient(int id, int bill) {
		Patient p=findPatientById(id);
		
		if(p!=null) {
			p.setBill(bill);
		}
		
		patientRepo.save(p);
	}

	public void delPatient(int id) {
	    Patient p=findPatientById(id);
	    
	    if(p!=null) {
	    	patientRepo.deleteById(id);
	    	System.out.println("pateint deleted succefully :");
	    }
		
	}
	
}



