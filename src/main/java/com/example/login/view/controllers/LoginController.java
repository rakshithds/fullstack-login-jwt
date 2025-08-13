package com.example.login.view.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.login.config.security.AuthenticationService;
import com.example.login.config.security.LoginRequest;

import ch.qos.logback.core.util.SystemInfo;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class LoginController {

	@Autowired
	private AuthenticationService authenticationService;

	@Autowired
	private BuildProperties buildProperties;

	@GetMapping("/login")
	public ModelAndView index(@RequestParam(value = "redirect_url", required = false) String redirectUrl) {
		if (redirectUrl == null || redirectUrl.isEmpty()) {
	        redirectUrl = "/home"; // default
	    }
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("/index");
		modelAndView.addObject("redirect_url", redirectUrl);
		modelAndView.addObject("version", buildProperties.getVersion());
		modelAndView.addObject("system", new SystemInfo());
		return modelAndView;
	}

	@PostMapping("/auth")
	public String login(@ModelAttribute LoginRequest loginrequest, Model model, RedirectAttributes redirectAttributes) {
		try {
			String token = authenticationService.generateToken(loginrequest.getUsername());
			String redirectUrl = loginrequest.getRedirectUrl();
			boolean isValidRedirectUrl = (redirectUrl != null && redirectUrl.startsWith("/"));
			if (!isValidRedirectUrl) {
				log.info("Redirecting to default module as redirect URL is wrong or empty");
				redirectUrl = "/home";
			}
			redirectAttributes.addFlashAttribute("token", token);
			redirectAttributes.addFlashAttribute("redirectUrl", redirectUrl);

			return "redirect:/welcome";
		} catch (LockedException e) {
			log.error("Error occured while login and user is disabled{} ", e.getMessage());
			model.addAttribute("errorlock", e.getMessage());
			model.addAttribute("version", 1.0);
			return "login/index";
		}
	}

}
