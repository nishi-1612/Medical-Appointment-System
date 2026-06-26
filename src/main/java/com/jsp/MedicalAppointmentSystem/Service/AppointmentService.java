package com.jsp.MedicalAppointmentSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.MedicalAppointmentSystem.Repository.AppointmentRepository;
import com.jsp.MedicalAppointmentSystem.dto.Appointment;

@Service
public class AppointmentService {

	@Autowired
	AppointmentRepository repository;
	
	
	//to insert appointment details into the database
	public String createAppointment(Appointment appointment){
         repository.save(appointment);
         return "Appointment Details Saved Successfully";
	}
	
	
	//to retrieve appointment details using id
	public Appointment getAppointmentByID(long id) {
		Optional<Appointment> opt = repository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			return null ;
		}
		
	}
	
	
	//to update doctor name and status using id
	public String updateAppointmentDoctor(long id,String newDoctorName,String newStatus){
          Appointment a  =getAppointmentByID(id);
		if(a!=null) {
			a.setDoctor_name(newDoctorName);
			a.setStatus(newStatus);
			repository.save(a);
			return "DOCTOR NAME AND STATUS UPDATED SUCCESSFULLY....";
		}
		else {
			return "THIS APPOINTMENT IS NOT AVAILABLE";
		}
		
}
	
	//TO DELETE APPOINTMENT BASED ON ID
	
	public String deleteAppointment(long id)
	{
		Appointment a =getAppointmentByID(id);
		if(a!=null) {
			repository.delete(a);
			return "APPOINTMENT DELETED SUCCESSFULLY...";
		}
		else {
			return "THIS APPOINTMENT IS NOT AVAILABLE";
		}
	}
	
	//to update patient  name and date using id
	
		public String updateAppointmentPatient(long id,String newPatientName,String newDate){
	          Appointment a  = getAppointmentByID(id);
			if(a!=null) {
				a.setPatient_name(newPatientName);
				a.setAppointment_date(newDate);
				repository.save(a);
				return "PATIENT  NAME AND DATE UPDATED SUCCESSFULLY....";
			}
			else {
				return "THIS APPOINTMENT IS NOT AVAILABLE";
			}
		}	
	
		
	//TO DELETE APPOINTMENTS WHOSE STATUS  ARE  CANCELLED
			
		public String deleteAppointmentsByStatus(){
			 repository.deleteAppointmentsBasedOnStatus();
			return "DELETED SUCCESSFULLY";
		}
	
	// TO RETRIEVE APPOINTMENTS BY DOCTOR NAME
 		public List<Appointment> getAppointmentByDocName(String name){
 			return repository.getAppointmentByDoctorName(name);
 		}
 		
 		
 		//GET APPOINMENT BASED ON DATE 
 		
 		public List<Appointment> getAppointmentByDate(String date)
 		{
 			return repository.getAppointmentByDate(date);
 		}
	
 		//TO GET ALL CONFIRMED APPOINTMENTS
 		
 		public List<Appointment> getAllConfirmedAppointment(){
 			
 			return repository.getAllConfirmedAppointments();
 		}
	
 		
	
	
	
}
