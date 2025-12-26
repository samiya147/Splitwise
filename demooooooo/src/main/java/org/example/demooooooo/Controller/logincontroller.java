package org.example.demooooooo.Controller;

import org.example.demooooooo.Service.Detail;
import org.example.demooooooo.Service.loginserivce;
import org.example.demooooooo.Service.signupserivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/LOGIN")
public class logincontroller
{
  @GetMapping
  public String LOGIN()
  {
      return "LOGIN";
  }
  @PostMapping
    public String LOGINPOST(@RequestParam String email, @RequestParam String password)
  {
      if(email.isEmpty() || password.isEmpty())
      {
          return "redirect:/LOGIN";
      }
     Detail detail = new Detail();
     String em= detail.getEmail();
      String pas=detail.getPassword();

  }

}
