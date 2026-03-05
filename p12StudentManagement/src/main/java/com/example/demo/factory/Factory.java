package com.example.demo.factory;

import com.example.demo.service.DocumentServiceImpl;
import com.example.demo.service.ExcelServiceImpl;
import com.example.demo.service.pdfsService;

public class Factory {
              
   public static DocumentServiceImpl getobject(String type) {
	   
	  if (type.equals("pdf")) {
		return new pdfsService();
	}
	  if (type.equals("excel")) {
		return new ExcelServiceImpl();
	}
	return null;
    	
    
    }
	
	
	
}
