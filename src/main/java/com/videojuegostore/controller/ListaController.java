package com.videojuegostore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.videojuegostore.service.VideojuegoService;

@Controller
public class ListaController {

    private final VideojuegoService videojuegoService;

    @Autowired
    public ListaController(VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("games", videojuegoService.buscarDestacados());
        model.addAttribute("active", "destacados");
        return "listado";
    }

    @GetMapping("/todos")
    public String todos(Model model) {
        model.addAttribute("games", videojuegoService.obtenerTodos());
        model.addAttribute("active", "todos");
        return "listado";
    }

}
