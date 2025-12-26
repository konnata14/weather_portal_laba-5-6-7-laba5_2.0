package com.example.weather_portal.controller;

import com.example.weather_portal.repository.FuelRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.weather_portal.model.Fuel;  // твоя модель топлива
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class FuelController {

    private final FuelRepository fuelRepository;

    public FuelController(FuelRepository fuelRepository) {
        this.fuelRepository = fuelRepository;
    }

    @GetMapping("/fuel")
    public String fuelList(Model model) {
        model.addAttribute("fuelList", fuelRepository.findAll());
        return "fuel-list";
    }

    // 🔹 Добавляем этот метод для просмотра одного топлива
    @GetMapping("/fuel/{id}")
    public String viewFuel(@PathVariable Long id, Model model) {
        Fuel fuel = fuelRepository.findById(id).orElseThrow();
        model.addAttribute("fuel", fuel);
        return "fuel-view"; // создаём шаблон fuel-view.html
    }
}

