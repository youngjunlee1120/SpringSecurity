package kr.ac.kopo.bookshop.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.ac.kopo.bookshop.model.Authority;
import kr.ac.kopo.bookshop.model.Member;
import kr.ac.kopo.bookshop.service.AuthorityService;
import kr.ac.kopo.bookshop.service.MemberService;

@Controller
@RequestMapping("/member")
public class MemberController {
	private final String path = "member/";
	
	@Autowired
	MemberService service;
	
	@Autowired
	AuthorityService authorityService;
	
	
	
	@GetMapping("/list")
	String list(Model model) {
		List<Member> list = service.list();
		
		model.addAttribute("list",list);
		
		return path + "list";
	} 
	
	@GetMapping("/add")
	String add() {
		return path + "add";
	}
	
	@PostMapping("/add")
	String add(Member item) {
		service.add(item);
		
		return "redirect:list";
	}
	
	@GetMapping("/update/{id}")
	String update(@PathVariable String id, Model model) {
		Member item = service.item(id);
		
		model.addAttribute("item", item);
		
		return path + "update";
	}
	
	@PostMapping("/update/{id}")
	String update(@PathVariable String id, Member item) {
		item.setId(id);
		
		service.update(item);
		
		return "redirect:../list";
	}
	
	@GetMapping("/delete/{id}")
	String delete(@PathVariable String id) {
		service.delete(id);
		
		return "redirect:../list";
	}
	
	@GetMapping("/authority/{id}/list")
	String authority(@PathVariable String id, Model model) {
		List<Authority> list = authorityService.list(id);
		
		model.addAttribute("list",list);
		
		return path + "authority";
	}
	
	@GetMapping("/authority/{id}/add/{authority}")
	String authority_add(@PathVariable String id, @PathVariable String authority) {
		Authority item = new Authority();
		item.setId(id);
		item.setAuthority(authority);
		
		authorityService.add_member(item);
		
		return "redirect:../list";
	}
	
	@GetMapping("/authority/{id}/delete/{authority}")
	String authority_delete(@PathVariable String id, @PathVariable String authority) {
		Authority item = new Authority();
		item.setId(id);
		item.setAuthority(authority);
		
		authorityService.delete_member(item);
		
		return "redirect:../list";
	}

}
