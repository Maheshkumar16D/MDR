package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.Factory;
import com.example.demo.service.DocumentServiceImpl;
import com.example.demo.service.ExcelServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DocumentsController {

	@GetMapping("print/{type}")
	String printInnvoice(@PathVariable String type) {
		
		DocumentServiceImpl ds= Factory.getobject(type);
		                    ds.readDatafromDb();
		                    ds.processData();
		                    return           ds.printData();
	
	}	
	
}
