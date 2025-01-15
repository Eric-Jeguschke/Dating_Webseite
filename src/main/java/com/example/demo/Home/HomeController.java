package com.example.demo.Home;


import com.example.demo.LogIn.LogIn;
import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private NutzerFilterRepository nutzerFilterRepository;


    @GetMapping("/home")
    public String showHome(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println("Der User " + userEmail + " ist eingeloggt!");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        System.out.println(nutzerProfil);
        if (nutzerProfil != null) {
            NutzerFilter userFilter = nutzerFilterRepository.findNutzerFilterByNutzer(nutzerProfil).orElse(null);
            model.addAttribute("filter", userFilter);
            model.addAttribute("filter", userFilter);
        } else {
            NutzerFilter newFilter = NutzerFilter.filter(null, null, null, 18, 99, nutzerProfil);
            model.addAttribute("filter", newFilter);
            nutzerFilterRepository.save(newFilter);
        }
        return "Home";
    }
}