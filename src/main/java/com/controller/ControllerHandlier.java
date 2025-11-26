package com.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.entities.ToDo;

@Controller
public class ControllerHandlier {
	@Autowired
ServletContext context;
	@RequestMapping("/home")
	public String home(Model m)
	{
		String str="home";
		m.addAttribute("page",str);
		List<ToDo> list = (List<ToDo>) context.getAttribute("list");
		m.addAttribute("todos",list);
		System.out.println("LIST = "+list);
		return "home";
	}
	@RequestMapping("/add")
	public String addToDO(Model m)
	{
		ToDo toDo = new ToDo();
		m.addAttribute("page","add");
		m.addAttribute("todo",toDo);
		return "home";
		
	}
	@RequestMapping(value = "/saveTodo", method = RequestMethod.POST)
	public String saveTodo(@ModelAttribute("toDo") ToDo t, Model m) {
	    System.out.println(t);
	    t.setTodoDate(new Date());
	  
	    List<ToDo> list = (List<ToDo>) context.getAttribute("list");
	    if (list == null) {
	        list = new ArrayList<ToDo>();
	        context.setAttribute("list", list);
	    }
	    
	    list.add(t);
	    m.addAttribute("todos", list);
	    m.addAttribute("msg", "Successfully added....");
	    m.addAttribute("page", "home");
	    return "home";
	}
}
