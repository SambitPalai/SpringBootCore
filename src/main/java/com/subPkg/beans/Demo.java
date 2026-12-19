package com.subPkg.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	
	@Value("${app.name}")
	private String name;

	@Value("${app.version}")
	private String version;

	@Value("${app.team}")
	private String team;
	
	public String toString() {
		return "Name: "+name+" | Version: "+version+" | Team: "+team;
	}
	
}
	