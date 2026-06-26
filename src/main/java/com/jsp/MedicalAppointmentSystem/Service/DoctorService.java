package com.jsp.MedicalAppointmentSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.MedicalAppointmentSystem.Repository.DoctorRepository;
import com.jsp.MedicalAppointmentSystem.dto.Doctor;

@Service
public class DoctorService {
    @Autowired
	DoctorRepository docrepo;
    
    public  String addDoctor(Doctor doc) {
    	docrepo.save(doc);
    	return "Doctor added "; 
    }
    
    public String deleteDoctorbyID(long id) {
    	docrepo.deleteById(id);
    	return "delete successfully";
    	
    }
    
    public List<Doctor> getAllDoctors(){
    	return  docrepo.findAll();
    }
    
    public Doctor getDoctorById( long  id) {
   Optional<Doctor> op = docrepo.findById(id);
   if(op.isPresent()) {
	   return op.get();
   }
   else {
	   return null;
   }
   
    }
    
}


