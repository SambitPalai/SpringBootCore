package com.subPkg.runners.commandLineRunner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subPkg.beans.Demo;

@Component
public class DemoCommandLineRunner implements CommandLineRunner{

	@Autowired
	private Demo demo;
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println("\n"+demo);
	}
	
}
