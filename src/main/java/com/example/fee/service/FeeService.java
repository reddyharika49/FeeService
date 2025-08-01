package com.example.fee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fee.entity.Fee;
import com.example.fee.repo.FeeRepository;

@Service
public class FeeService {
	
	@Autowired
	private FeeRepository repoObj;

	public List<Fee> getAllFee() {
		// TODO Auto-generated method stub
		return repoObj.findAll();
	}

	public Fee addFeeType(Fee fee) {
		// TODO Auto-generated method stub
		return repoObj.save(fee);
	}

	public List<Fee> getFeesByStudentId(int studentId) {
		// TODO Auto-generated method stub
		return repoObj.findByStudentId(studentId);
	}

}
