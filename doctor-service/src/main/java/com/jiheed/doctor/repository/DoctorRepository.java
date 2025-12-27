package com.jiheed.doctor.repository;

import com.jiheed.doctor.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
