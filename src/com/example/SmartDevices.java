package com.example;

public interface SmartDevices {
	void powerOn();
	void powerOff();
	void connectToWifi(String Network);
	
	default void deviceInfo() {
		System.out.println("Smart Device interface: Common device features");
	}
	static void deviceManufacture() {
		System.out.println("Device Manufecture: CISCO.net");
	}

}
