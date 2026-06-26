package com.jsp.MedicalAppointmentSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.jsp.MedicalAppointmentSystem.dto.Appointment;

import jakarta.transaction.Transactional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{
    
	@Modifying
    @Transactional
	@Query(value="delete from appointment a where a.status ='cancelled'",nativeQuery = true)
	public void deleteAppointmentsBasedOnStatus();
	
	
    @Query(value="select * from Appointment where doctor_name=?1",nativeQuery=true)
    public List<Appointment> getAppointmentByDoctorName(String doctorName);
	
	
	@Query(value="select * from Appointment where appointment_date=?1",nativeQuery=true)
	public List<Appointment> getAppointmentByDate(String date);
	
	
	@Query(value="select * from appointment where status='confirmed'",nativeQuery=true)
	public List<Appointment> getAllConfirmedAppointments();
	
}
