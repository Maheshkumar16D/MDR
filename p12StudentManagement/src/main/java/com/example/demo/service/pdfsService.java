package com.example.demo.service;

public class pdfsService extends DocumentServiceAB {

  
  
	

	   @Override
	   public void processData() {
		// TODO Auto-generated method stub
		System.out.println("processDataForPdf");
	   }

	   @Override
	   public String printData() {
		// TODO Auto-generated method stub
		   System.out.println("printpdf");
		return "Pdf";
	   }
	
}
