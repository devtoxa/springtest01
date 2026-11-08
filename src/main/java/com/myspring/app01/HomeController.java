package com.myspring.app01;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.myspring.model.Person;
import com.myspring.model.PersonService;

@Controller
public class HomeController {

	@Autowired
	private PersonService service;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String home(Locale locale, Model model) {
		Date date = new Date();
		DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, locale);
		String formattedDate = dateFormat.format(date);
		System.out.println(formattedDate);
		model.addAttribute("serverTime", formattedDate);
		return "home";
	}

	@GetMapping("person_insert")
	public String insert() {
		return "insert";
	}

	@PostMapping("person_insert")
	public String insert(@ModelAttribute Person person) {
		/*
		 * @ModelAttribute 생략 가능 - 기본값임
		 */

		// 받아온 person을 DB에 넣기 (mybatis) 사용
		service.insert(person);

		return "redirect:person_list";
	}

	@GetMapping("person_view")
	public String view(String id, Model model) {
		Person person = service.view(id);
		model.addAttribute("person", person);
		return "view";
	}

	@GetMapping("person_delete")
	public String delete(String id) {
		service.delete(id);
		return "redirect:person_list";
	}

	@GetMapping("person_update")
	public String update(String id, Model model) {
		Person person = service.view(id);
		model.addAttribute("person", person);
		return "update";
	}

	@PostMapping("person_update")
	public String update(Person person) {
		service.update(person);
		return "redirect:person_list";
	}

//	@GetMapping("person_list")
//	public String list(Model model) {
//		List<Person> arr = service.list();
//		model.addAttribute("persons", arr);
//		int count = service.countAll();
//		model.addAttribute("count", count);
//		return "list";
//	}

	@GetMapping("person_list")
	public String list(Model model, @RequestParam(value = "word", required=false, defaultValue="name") String word,
			@RequestParam(value = "field", required=false, defaultValue="") String field) {
		List<Person> arr = service.list( field, word);
		
		int count = service.count(field, word);
		model.addAttribute("persons", arr);
		model.addAttribute("count", count);
		return "list";
	}
}
