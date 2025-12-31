package com.alpha.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.hospital.entity.Patient;
import com.alpha.hospital.service.PatientService;

@RestController
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	@PostMapping("/patient")
	public void postPatient(@RequestBody Patient p) {
		patientService.savePatient(p);
	}
	
	@GetMapping("/findpatient")
	public Patient findPatientByDb(@RequestParam int id) {
		System.out.println(id);
		return patientService.findPatientById(id);
	}
	
	@PutMapping("/updatpatient")
	public void updatPatient(@RequestParam int id, @RequestParam int newbill) {
	     patientService.updatePatient(id, newbill);
	}
	
	@DeleteMapping("/deletepatient")
	public void deletePatient(@RequestParam int id) {
		patientService.delPatient(id);
	}

	
}
