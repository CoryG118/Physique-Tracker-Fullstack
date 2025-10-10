package com.CoryG118.PhysiqueTrackerFullstack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

        // All Data points and averages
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

        List<Double> lArm = entries.stream()
                .map(PhysiqueEntry::getLArm).toList();

        List<Double> rArm =entries.stream()
                .map(PhysiqueEntry::getRArm).toList();

        List<Double> legs = entries.stream()
                        .map(e->(e.getLLeg() + e.getRLeg()) / 2).toList();

        List<Double> lLeg = entries.stream()
                .map(PhysiqueEntry::getLLeg).toList();

        List<Double> rLeg = entries.stream()
                .map(PhysiqueEntry::getRLeg).toList();


        // For the list of five
        List<PhysiqueEntry> recent = entries.stream().sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                        .limit(5).toList();

        model.addAttribute("dates",dates);
        model.addAttribute("weights", weights);
        model.addAttribute("chests", chests);
        model.addAttribute("waists", waists);
        model.addAttribute("arms",arms);
        model.addAttribute("lArm", lArm);
        model.addAttribute("rArm", rArm);
        model.addAttribute("legs", legs);
        model.addAttribute("lLeg", lLeg);
        model.addAttribute("rLeg", rLeg);
        model.addAttribute("entries", entries);


        model.addAttribute("recent",recent);


        return "index";
    }

    @GetMapping("/entries")
    public String viewAllEntries(Model model){
        List<PhysiqueEntry> entries = repository.findAll();

        model.addAttribute("entries", entries);

        return "entries";

    }


    @PostMapping("/add")
    public String addEntry(PhysiqueEntry entry){

        repository.save(entry);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String deleteEntry(@PathVariable Long id){
        repository.deleteById(id);
        return "redirect:/entries";
    }


}
