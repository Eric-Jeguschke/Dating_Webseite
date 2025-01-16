package com.example.demo.Home;


import com.example.demo.LogIn.LogIn;
import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.example.demo.NutzerProfil.NutzerProfilService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


// von Eric Jeguschke
@Controller
public class HomeController {

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private NutzerFilterRepository nutzerFilterRepository;

    @Autowired
    private NutzerProfilService nutzerProfilService;


    @GetMapping("/home")
    public String showHome(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println("Der User " + userEmail + " ist eingeloggt!");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil != null) {
            NutzerFilter userFilter = nutzerFilterRepository.findNutzerFilterByNutzer(nutzerProfil).orElse(null);
            model.addAttribute("nutzerProfilID", nutzerProfil.getNutzerID());
            if(userFilter == null) {
                userFilter = NutzerFilter.filter(null, null, null, 18, 99, nutzerProfil);
                nutzerFilterRepository.save(userFilter);
            }
            model.addAttribute("filter", userFilter);
            boolean hasMatch = nutzerProfilService.hasChat(nutzerProfil.getNutzerID());
            model.addAttribute("hasMatch", hasMatch);
            return "Home";
        } else {
            NutzerFilter newFilter = NutzerFilter.filter(null, null, null, 18, 99, nutzerProfil);
            model.addAttribute("filter", newFilter);
            nutzerFilterRepository.save(newFilter);
            model.addAttribute("hasMatch", false);
            return "redirect:/profil";
        }
    }
}