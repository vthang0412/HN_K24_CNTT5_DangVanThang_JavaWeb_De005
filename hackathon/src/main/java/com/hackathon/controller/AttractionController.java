package com.hackathon.controller;

import com.hackathon.model.Attraction;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/attraction")
public class AttractionController {

    private List<Attraction> ats = new ArrayList<>();

    public AttractionController() {
        Attraction a = new Attraction();
        a.setId(1);
        a.setName("Vinh Ha Long");
        a.setLocation("Quang Ninh");
        a.setDescription("Khu du lich");
        a.setRating(5.0);
        a.setCoverImage("img");
        ats.add(a);
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("attraction", ats);
        return "attraction-list";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("attraction", new Attraction());
        return "attraction-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") int id, Model model){
        for(Attraction a : ats){
            if(a.getId() == id){
                model.addAttribute("attraction", a);
                return "attraction-form";
            }
        }
        return "redirect:/attraction";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("attraction") Attraction a,
                       BindingResult result){

        if(result.hasErrors()){
            return "attraction-form";
        }

        boolean exists = false;

        for(int i = 0; i < ats.size(); i++){
            if(ats.get(i).getId() == a.getId()){
                ats.set(i, a);
                exists = true;
                break;
            }
        }

        if(!exists){
            ats.add(a);
        }

        return "redirect:/attraction";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id){
        ats.removeIf(a -> a.getId() == id);
        return "redirect:/attraction";
    }
}