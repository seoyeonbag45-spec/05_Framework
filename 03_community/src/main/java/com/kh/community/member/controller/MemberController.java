package com.kh.community.member.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.kh.community.member.model.dto.MemberDTO;

@Controller
@RequestMapping("/member")
public class MemberController {
	@GetMapping("/join")
	public String joinForm() {
		return "member/join";
	}
	@PostMapping("/join")
	public String join(@ModelAttribute MemberDTO member,
			MultipartFile prifileImage) {
		System.out.println(member);
		System.out.println(prifileImage);
		
		return "redirect:/member/join";
		
	}

}
