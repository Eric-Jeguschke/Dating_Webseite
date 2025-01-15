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
    public String showHome(HttpSession session, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println("Der User " + userEmail + " ist eingeloggt!!");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil != null) {
            NutzerFilter filter = nutzerFilterRepository.findNutzerFilterByNutzer(nutzerProfil).orElse(null);
            if (filter != null && filter.getNutzer() == null) {
                NutzerFilter newFilter = NutzerFilter.filter("default", "default", "default", 18, 99, nutzerProfil);
                nutzerFilterRepository.save(newFilter);
                model.addAttribute(newFilter);
            } else {
                model.addAttribute("filter", filter);
            }
        }
        return "Home";
    }
}