package pl.vistula.task1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * HelloController is the main controller for handling HTTP requests.
 * It demonstrates both REST responses and MVC pattern with Thymeleaf views.
 * 
 * @Controller annotation marks this class as a Spring MVC controller
 * that can handle web requests and return views.
 */
@Controller
public class HelloController {

    /**
     * Handles GET requests to the root path "/".
     * @ResponseBody annotation tells Spring to return the string directly
     * as the HTTP response body, not as a view name.
     * 
     * @return Simple greeting message as plain text
     */
    @GetMapping(value = "/")
    @ResponseBody
    public String hello() {
        return "Hello Vistula, in my first Spring controller.";
    }

    /**
     * Handles GET requests to "/greeting" path.
     * This method demonstrates the MVC pattern by returning a view name
     * and passing data to the view through the Model object.
     * 
     * @param name Optional request parameter with default value "World"
     * @param model Spring's Model object used to pass data to the view
     * @return Name of the Thymeleaf template to render (greeting.html)
     */
    @GetMapping(value = "/greeting")
    public String greeting(
            @RequestParam(name = "name", required = false, defaultValue = "World") String name,
            Model model) {
        // Adding the name attribute to the model so it can be accessed in the template
        model.addAttribute("name", name);
        return "greeting";
    }

    /**
     * Additional endpoint demonstrating another greeting page.
     * Shows how to pass multiple attributes to a view.
     * 
     * @param model Spring's Model object
     * @return Name of the welcome template
     */
    @GetMapping(value = "/welcome")
    public String welcome(Model model) {
        model.addAttribute("title", "Welcome to Task1 Application");
        model.addAttribute("message", "This is a Spring Boot MVC application created for Vistula University.");
        return "welcome";
    }
}

