package com.jsp.MedicalAppointmentSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.MedicalAppointmentSystem.Service.AppointmentService;
import com.jsp.MedicalAppointmentSystem.Service.DoctorService;
import com.jsp.MedicalAppointmentSystem.dto.Appointment;
import com.jsp.MedicalAppointmentSystem.dto.Doctor;

@RestController
public class AppointmenController {

	@Autowired
	AppointmentService service;
	
	
	//REST API TO INSERT APPOINTMENT INTO DATABASE
	@PostMapping("/appointment")
	public String insertAppointment( @RequestBody Appointment appointment)
	{
		return service.createAppointment(appointment);
	}
	
	//REST API TO DELETE BASED ON ID 
	@DeleteMapping("/appointment")
	public String deleteAppointment(@RequestParam long id)
	{
	    return service.deleteAppointment(id);
	}
	
	//REST API TO RETRIEVE APPOINTMENT USING ID
	@GetMapping("/appointment")
	public Appointment getAppointment(@RequestParam long id) {
		return service.getAppointmentByID(id);
	}
	
	//REST API TO UPDATE DOCTOR NAME AND STATUS BASED ON ID
	@PutMapping("/appointment")
	public String updateDoctorAndStatus(@RequestParam long id,@RequestParam String name, @RequestParam String status) {
		return service.updateAppointmentDoctor(id, name, status);
	}
	
	
	//DELETE APPOINTMENT WHOSE STATUS IS CANCELLED
	@DeleteMapping("/cancel")
	public String deleteAppointmentByStatus() {
		return service.deleteAppointmentsByStatus();
	}
	
	//TO RETRIEVE  APPOINTMENT BY DOCTOR NAME
	@GetMapping("/doctor")
	public List<Appointment> getAppointmentByDoctorName(@RequestParam String name){
		return service.getAppointmentByDocName(name);
	}
	
	//TO FIND APPOINTMENTS ON SPECIFIC DATES 
	@GetMapping("/dates")
	public List<Appointment> getAllDated(@RequestParam  String date){
		return service.getAppointmentByDate(date);
	}
	
	
	//REST API TO RETRIEVE ALL CONFIRMED APPOINTMENTS
	    @GetMapping("/confirm")
		public List<Appointment> getAllConfirmedAppointment(){
			return service.getAllConfirmedAppointment();
		}
		
	
	// REST API TO UPDATE PATIENT NAME AND APPOINTMENT DATE BY ID
	    @PutMapping("/patient")
	    public String updatePatientNameAndDate(@RequestParam int id,@RequestParam String name, @RequestParam   String date) {
	    	return service.updateAppointmentPatient(id, name, date);
	    }
	
	  @Autowired
	  DoctorService docserv;
		
		@PostMapping("/doctor")
		public  String addDoctor( @RequestBody Doctor doc){
			return docserv.addDoctor(doc);
			
		}
		@GetMapping("/doctor")
		public List<Doctor> getDoctors(){
			return docserv.getAllDoctors();
		}
		
		@GetMapping("/doctorByID")
		public Doctor getDoctorById(@RequestParam long  id) {
			return docserv.getDoctorById(id);
		}
		
		
	
	
	
}
