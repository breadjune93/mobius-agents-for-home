package com.agent.mobius.home;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    /**
     * 로그인 페이지
     */
    @GetMapping("/login")
    public String login() {
        return "views/login";
    }

    /**
     * Nexus (파일런 갤러리) 페이지
     */
    @GetMapping("/nexus")
    public String nexus() {
        return "views/nexus";
    }

    /**
     * Pylon (채팅방) 페이지
     */
    @GetMapping("/pylon")
    public String pylon() {
        return "views/pylon";
    }
}
