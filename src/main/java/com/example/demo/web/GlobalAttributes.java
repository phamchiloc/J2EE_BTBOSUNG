package com.example.demo.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class GlobalAttributes {

    /**
     * Add session ID to model for all requests
     */
    @ModelAttribute("sessionId")
    public String getSessionId(HttpServletRequest request) {
        HttpSession session = request.getSession(true);
        return session.getId();
    }

    /**
     * Add site name to model
     */
    @ModelAttribute("siteName")
    public String getSiteName() {
        return "E-Commerce Shop";
    }
}
