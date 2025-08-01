package com.example.fee.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fee.entity.Fee;

@Repository
public interface FeeRepository extends JpaRepository<Fee, Integer> {

	List<Fee> findByStudentId(int studentId);

}
