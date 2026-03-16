package br.com.fiap.vitoramorim.jogadorfutebol.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping
public class JogadorController {

    @GetMapping ("/jogadores")
    public String jogador() {
        return "Jogadores: Cristiano Ronaldo, Lionel Messi, Vini Jr";
    }
}