package org.example.test.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.test.model.Spacecraft;
import org.example.test.service.SpacecraftService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
public class SpacecraftController {

    private final SpacecraftService service;

    @GetMapping("/")
    public String home(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            Model model
    ){
        model.addAttribute("data", service.getAll(page, keyword));
        model.addAttribute("keyword", keyword);
        return "list";
    }


    @GetMapping("/create")
    public String createFrom(Model model){
        model.addAttribute("spacecraft", new Spacecraft());
        return "form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute Spacecraft spacecraft,
            BindingResult result
    ){
        if(result.hasErrors()) {
            return "form";
        }
        service.save(spacecraft);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@RequestParam Long id, Model model){
        model.addAttribute("spacecraft", service.findById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@RequestParam Long id){
        service.delete(id);
        return "redirect:/";
    }

}
