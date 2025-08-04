package com.example.thymeleftTest.controller;

import com.example.thymeleftTest.dto.IveMember;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    // http://localhost:8080/main
    // http://localhost:8080/
    // 두 주소 모두 실행 가능
    // 밑의 함수를 받아서 실행한다.
    @GetMapping({"main", "/"})
    public String mainPage() {
        return "mainPage";
    }

    @GetMapping("/link")
    public String linkPage(Model model) {
        IveMember member = new IveMember("장원영", 21, "서울");
        model.addAttribute("jang", member);
        return "/link/link_test";
    }
}