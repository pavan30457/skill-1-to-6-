		package klu.SpringBoot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@ResponseBody
@RequestMapping("/controller")
public class User {
	
	@GetMapping("/welcome")
	//@ResponseBody
public String display() {
	return "welcome controller";
}
	@GetMapping("/d1")
	//@ResponseBody
	public String display1() {
		return "Controller from display1 method";
		
	}
	@GetMapping("/d2")
	//@ResponseBody
	public String display2() {
		return "Controller from display2 method";
		
	}
	
	@GetMapping("/d3")
	
	public int display3() {
		return 12;
	}
	// with parameter name   @Requestparam     http://localhost:3457/controller/d9?id=19
	@GetMapping("/d9")
	public int display9(@RequestParam("id") int uid) {
		return uid;
	}
	@GetMapping("/d11")
	public int display11(@RequestParam("i") int a,@RequestParam("j") int b) {
		return a+b;
	}
	
	@GetMapping("/d12")
	public String display12(@RequestParam("n") String name) {
		return name;
	}
	//without parameter name    @Pathvariable    http://localhost:3457/controller/d10/19695
		@GetMapping("/d10/{eid}")
		public int display10(@PathVariable("eid") int uid1) {
			return uid1;
		}
		
		
		
		
	
@GetMapping("/d4")
	
	public String display4() {
		return "Controller from dispaly4 method";
	}
@GetMapping(value="/d5")

public String display5() {
	return "Controller from dispaly5 method";
}
@GetMapping(path="/d6")

public String display6() {
	return "Controller from dispaly6 method";
}
}
