package com.example.demo;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertObjToJson {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		Customer c=new Customer(1,"vikash","vikash@gmail.com");
		
		ObjectMapper mapper=new ObjectMapper();
		mapper.writeValue(new File("Customer.json"), c);
		
		System.out.println("completed");
	}
}
