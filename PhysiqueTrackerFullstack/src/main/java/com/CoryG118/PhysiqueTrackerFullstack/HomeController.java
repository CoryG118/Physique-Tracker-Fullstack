package com.CoryG118.PhysiqueTrackerFullstack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;


@Controller
public class HomeController {

    private final PhysiqueEntryRepository repository;

    @Autowired
    public HomeController(PhysiqueEntryRepository repository){
        this.repository = repository;
    }

    @GetMapping("/")
    public String index(Model model){
        List<PhysiqueEntry> entries = repository.findAll();

        List<String> dates = entries.stream()
                        .map(e-> e.getDate().toString()).toList();

        List<Double> weights = entries.stream()
                        .map(PhysiqueEntry::getWeight).toList();

        List<Double> chests = entries.stream()
                        .map(PhysiqueEntry::getChest).toList();

        List<Double> waists = entries.stream()
                        .map(PhysiqueEntry::getWaist).toList();

        List<Double> arms = entries.stream()
                        .map(e->(e.getLArm() + e.getRArm()) / 2).toList();

        List<Double> legs = entries.stream()
                        .map(e->(e.getLLeg() + e.getRLeg()) / 2).toList();



        model.addAttribute("dates",dates);
        model.addAttribute("weights", weights);
        model.addAttribute("chests", chests);
        model.addAttribute("waists", waists);
        model.addAttribute("arms",arms);
        model.addAttribute("legs", legs);
        model.addAttribute("entries", entries);


        return "index";
    }

    @PostMapping("/add")
    public String addEntry(PhysiqueEntry entry){

        repository.save(entry);
        return "redirect:/";
    }


}
