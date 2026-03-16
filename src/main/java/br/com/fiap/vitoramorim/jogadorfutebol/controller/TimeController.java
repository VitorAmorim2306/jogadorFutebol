package br.com.fiap.vitoramorim.jogadorfutebol.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping
public class TimeController {

    @GetMapping ("/times")
    public String time() {
        return "Times Disponiveis: Real Madrid, Barcelona, Manchester United";
    }

    @GetMapping ("times/destaque")
    public String timeDestaque() {
        return "Time destaque da temporada: real Madrid";
    }
}