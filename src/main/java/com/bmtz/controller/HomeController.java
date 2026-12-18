package com.bmtz.controller;

import com.bmtz.model.AppStatus;
import com.bmtz.service.SystemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * MVC Controller handling web page requests.
 */
@Controller
public class HomeController {

    private final SystemService systemService;

    public HomeController(SystemService systemService) {
        this.systemService = systemService;
    }

    @GetMapping("/")
    public String index(Model model) {
        AppStatus appStatus = systemService.getAppStatus();
        model.addAttribute("appStatus", appStatus);
        return "index";
    }
}
