package com.example.lab3;

import com.example.lab3.entity.Oblast;
import com.example.lab3.entity.Region;
import com.example.lab3.entity.Settlement;
import com.example.lab3.entity.User;
import com.example.lab3.repository.OblastRepository;
import com.example.lab3.repository.RegionRepository;
import com.example.lab3.repository.SettlementRepository;
import com.example.lab3.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@Slf4j
public class WebController {

    private final RegionRepository regionRepository;
    private final OblastRepository oblastRepository;
    private final SettlementRepository settlementRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public WebController(RegionRepository regionRepository, OblastRepository oblastRepository, SettlementRepository settlementRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.regionRepository = regionRepository;
        this.oblastRepository = oblastRepository;
        this.settlementRepository = settlementRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping({"/", "/index"})
    public String home() {
        log.info("Accessed home page");
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        log.info("Accessed login page");
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        log.info("Accessed register page");
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        log.info("Attempting to register user: {}", username);
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Користувач з таким ім'ям вже існує");
            return "register";
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        log.info("Successfully registered user: {}", username);
        return "redirect:/login?registered";
    }

    @GetMapping("/data")
    public String data(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        log.info("User {} accessed data page", auth.getName());

        model.addAttribute("regions", regionRepository.findAll());
        model.addAttribute("oblasts", oblastRepository.findAll());
        model.addAttribute("settlements", settlementRepository.findAll());

        return "data";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        log.info("Accessed add data page");
        model.addAttribute("regions", regionRepository.findAll());
        model.addAttribute("oblasts", oblastRepository.findAll());
        return "add";
    }

    // --- ADDITION ENDPOINTS ---

    @PostMapping("/add/region")
    public String addRegion(@RequestParam("name") String name) {
        log.info("Adding new region: {}", name);
        Region region = new Region();
        region.setName(name);
        regionRepository.save(region);
        return "redirect:/data";
    }

    @PostMapping("/add/oblast")
    public String addOblast(@RequestParam("name") String name, @RequestParam("regionId") Long regionId) {
        log.info("Adding new oblast: {} to region ID: {}", name, regionId);
        Oblast oblast = new Oblast();
        oblast.setName(name);
        regionRepository.findById(regionId).ifPresent(oblast::setRegion);
        oblastRepository.save(oblast);
        return "redirect:/data";
    }

    @PostMapping("/add/settlement")
    public String addSettlement(@RequestParam("name") String name, @RequestParam("population") Integer population, @RequestParam("oblastId") Long oblastId) {
        log.info("Adding new settlement: {} to oblast ID: {}", name, oblastId);
        Settlement settlement = new Settlement();
        settlement.setName(name);
        settlement.setPopulation(population);
        oblastRepository.findById(oblastId).ifPresent(settlement::setOblast);
        settlementRepository.save(settlement);
        return "redirect:/data";
    }

    // --- DELETION ENDPOINTS ---

    @PostMapping("/delete/region/{id}")
    public String deleteRegion(@PathVariable Long id) {
        log.info("Deleting region ID: {}", id);
        regionRepository.deleteById(id);
        return "redirect:/data";
    }

    @PostMapping("/delete/oblast/{id}")
    public String deleteOblast(@PathVariable Long id) {
        log.info("Deleting oblast ID: {}", id);
        oblastRepository.deleteById(id);
        return "redirect:/data";
    }

    @PostMapping("/delete/settlement/{id}")
    public String deleteSettlement(@PathVariable Long id) {
        log.info("Deleting settlement ID: {}", id);
        settlementRepository.deleteById(id);
        return "redirect:/data";
    }
}