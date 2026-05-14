package com.wipro.docker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping ("/api/v1/docker")
@RestController

public class DockerController {
	@GetMapping
	public String showPage()
	{
		return "welcome to docker page";
	}

}

