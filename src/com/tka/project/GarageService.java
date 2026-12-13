package com.tka.project;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GarageService {
	private Map<String,Customer> customerMap;
	private List<Service> availableService;
	
	public GarageService() throws FileNotFoundException
	{
		this.customerMap=new HashMap<>();
		this.availableService=new ArrayList<Service>();
		loadServices();
	}
	
	public void loadServices() 
	{
		availableService.add(new Service("Car Wash",500));
		availableService.add(new Service("Oil Change",700));
		availableService.add(new Service("Wheel Alignment",300));
		availableService.add(new Service("Tyre Replacement",3000));
		availableService.add(new Service("Puncture",50));
	}
	
	public void addCustomer(String name,String Phone,String carNumber,String model) 
	{
		Car car=new Car(carNumber,model);
		Customer customer=new Customer(name, Phone, car);
		customerMap.put(carNumber, customer);
		System.out.println("Customer added successfully...");
	}
	
	public void createInovice(String carNumber)
	{
		if(!customerMap.containsKey(carNumber)) 
		{
			System.out.println("No Customer Found with car number: "+carNumber);
			return;
		}
		Scanner sc=new Scanner(System.in);
		Customer customer=customerMap.get(carNumber);
		Invoice invoice=new Invoice(customer);
		System.out.println("Available Service:");
		for(int i=0;i<availableService.size();i++) 
		{
			System.out.println((i+1)+". "+availableService.get(i).getName()
					+" - ₹"+availableService.get(i).getPrice());
		}
		
		while(true)
		{
			System.out.println("Enter Service number to add or 0 to finish");
			int choice=sc.nextInt();
			if(choice==0) {
				break;
			}
			if(choice>0 && choice<=availableService.size()) 
			{
				invoice.addService(availableService.get(choice-1));
				System.out.println("Service Done...");
			}
			else {
				System.out.println("Invalid Choice");
			}
		}
		invoice.printInvoice();
	}
	
}
