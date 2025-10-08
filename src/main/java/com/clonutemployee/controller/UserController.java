package com.clonutemployee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.clonutemployee.entities.empDtls;
import com.clonutemployee.repository.empRepository;

@Controller
public class UserController {

	@Autowired
	private empRepository repo; // Assuming empRepository handles empDtls entity

	@GetMapping("/")
	public String home() {
		return "index"; // Assuming "index.html" is your homepage template
	}

	@Autowired
	empRepository empSrv;

	/*
	 * @RequestMapping("/empDtls") public List<empDtls> getEmpDtls() { return
	 * ((UserController) empSrv).getEmpDtls(); }
	 */
	
	  @GetMapping("/empDtls")
	    public String getEmpDtls(Model model) {
	        List<empDtls> empDtlsList = repo.findAll();
	        model.addAttribute("empDtlsList", empDtlsList);
	        return "empDtls"; // Assuming "empDtls.html" is your template to display empDtls data
	  }
	  
	@PostMapping("/register")
	public String register(@ModelAttribute empDtls u, RedirectAttributes redirectAttributes) {
	    repo.save(u); // Saves empDtls entity to the repository
	    redirectAttributes.addFlashAttribute("message", "Biodata Creation Successfully...");
	    return "redirect:/"; // Redirects to the homepage after successful registration
	}
	
	/*
	 * @PostMapping("/deleteEmpDtls") public String
	 * deleteEmpDtls(@RequestParam("id") Long id, RedirectAttributes
	 * redirectAttributes) { repo.deleteById(id); // Deletes empDtls record by ID
	 * redirectAttributes.addFlashAttribute("message",
	 * "Employee Details Deleted Successfully"); return "redirect:/empDtls"; //
	 * Redirects back to the list of empDtls after deletion }
	 */
	/*
	 * @PostMapping("/register") public String register(@ModelAttribute empDtls u,
	 * HttpSession session) {
	 * 
	 * // System.out.println(u);
	 * 
	 * repo.save(u); session.setAttribute("message",
	 * "Biodata Creation Successfully...");
	 * 
	 * return "redirect:/"; }
	 */
}
