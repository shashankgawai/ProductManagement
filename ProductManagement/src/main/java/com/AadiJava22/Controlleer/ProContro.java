package com.AadiJava22.Controlleer;

import com.AadiJava22.Repo.ProRepo;

import jakarta.validation.Valid;

import java.util.Optional;

import org.hibernate.dialect.function.ListaggStringAggEmulation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AadiJava22.Entity.product;

@Controller
public class ProContro {

	@Autowired
	ProRepo proRepo;

	@GetMapping("/")
	public String indexPage(Model model) {

		product product = new product();

		model.addAttribute("product", product);

		return "index";
	}

	@PostMapping("/save")
	public String savePage(@Valid @ModelAttribute("product") product product, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "index";
		}

		proRepo.save(product);
		model.addAttribute("msg", "Data Saved Successfully");
		return "index";
	}

	@GetMapping("/products")
	public String GetAllData(Model model) {
		model.addAttribute("products", proRepo.findAll());
		return "products";
	}

	@GetMapping("/edit")
	public String EditData(@RequestParam("pid") Integer id, Model model) {
		Optional<product> p = proRepo.findById(id);

		if (p.isPresent()) {

			product product = p.get();
			proRepo.save(product);
			model.addAttribute("product", product);
		}

		return "index";
	}
	
	@GetMapping("/delete")
	public String DeleteById(@RequestParam("pid")Integer id,Model model)
	{
	  Optional<product> p=proRepo.findById(id);
	  if(p.isPresent())
	  {
		  proRepo.deleteById(id);
		  model.addAttribute("msg", "Delete Succssfully");
			model.addAttribute("products", proRepo.findAll());

	  }
		
		return"products";
	}

}
