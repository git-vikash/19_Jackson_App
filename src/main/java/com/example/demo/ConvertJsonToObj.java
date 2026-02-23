package com.example.demo;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertJsonToObj {
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		File f=new File("Customer.json");
		
		ObjectMapper mapper=new ObjectMapper();
		Customer cus=mapper.readValue(f,Customer.class);
		System.out.println(cus);
	}
}
