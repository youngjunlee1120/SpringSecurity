package kr.ac.kopo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/orders")
@PreAuthorize("hasRole('ORDERS')")
public class OrdersrController {
	private final String path = "orders/";
	
	@GetMapping("/list")
	String list() {
		return path + "list";
	}
	
}
