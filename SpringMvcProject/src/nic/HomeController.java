package nic;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class HomeController {
@RequestMapping(value="ok", method=RequestMethod.GET)


public ModelAndView  open()
	{
		String s="Raja is good";
		System.out.println("in");
		return new ModelAndView("A","modi",s);
	}
	
	
}
