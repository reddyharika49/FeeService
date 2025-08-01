package com.example.fee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.fee.entity.Fee;
import com.example.fee.service.FeeService;

@RestController
public class FeeController {
	
	@Autowired
	private FeeService serviceObj;
	
	@GetMapping("/allfees")
	public List<Fee> getAllFee()
	{
		return serviceObj.getAllFee();
	}
	
	@PostMapping("/addFee")
	public Fee addFeeType(@RequestBody Fee addfee)
	{
		return serviceObj.addFeeType(addfee);
	}
	
	@GetMapping("/fees/student/{studentId}")
	public List<Fee> getFeesByStudentId(@PathVariable("studentId") int studentId)
	{
		return serviceObj.getFeesByStudentId(studentId);
	}

}
