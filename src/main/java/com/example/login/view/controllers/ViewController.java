package com.example.login.view.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class ViewController {
	String[] views = { "admin", "about", "forgot-password", "apps", "home", "execution", "docs" };

	public String resolveViewRoute(HttpServletRequest request) {

		final String url = request.getRequestURI();
		log.debug("Request URL --> {}", url);

		String targetModule = null;

		for (String view : views) {
			if (url.startsWith("/" + view)) {
				targetModule = "/" + view;
				break;
			}
		}

		if (targetModule == null) {
			String token = request.getParameter("t-at");
			// return "redirect:/home?t-at=" + token;
			return "forward:/home";
		}

		log.info("Request URL {} to module {}", url, targetModule);
		return "forward:" + targetModule + "/index.html";
	}

	@GetMapping("/welcome")
	public ModelAndView welcome(@ModelAttribute("token") String token,
			@ModelAttribute("redirectUrl") String redirectUrl) {
		log.info("redirectUrl recevied form Logincontroller is {}", redirectUrl);
		ModelAndView modelAndView = new ModelAndView();
		if (StringUtils.hasLength(token)) {
			modelAndView.setViewName("welcome");
			modelAndView.addObject("redirectUrl", redirectUrl);
			modelAndView.addObject("token", token);
			return modelAndView;
		} else {
			return new ModelAndView("redirect:/login");
		}
	}
}
