package com.jsp.MedicalAppointmentSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.MedicalAppointmentSystem.dto.Doctor;

public interface DoctorRepository  extends JpaRepository<Doctor, Long>{
  
}
