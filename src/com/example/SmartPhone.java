package com.example;

public class SmartPhone implements SmartDevices {
	@Override 
	public void powerOn() {
		System.out.println("SmartPhone is powerd ON.");
	}
	@Override
	public void powerOff() {
		System.out.println("Smartphone is powered off");
	}
	@Override
	public void connectToWifi(String network) {
		System.out.println("Smartphone is connected to: "+network);
	}
	
}
