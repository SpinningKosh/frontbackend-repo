package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.PersonaEntity;
import com.example.demo.interfaces.IPersonaService;

@Controller
@RequestMapping("/crud/personas/")
@CrossOrigin(origins = "*")
public class PersonaController {
    @Autowired
    private IPersonaService service;

    @GetMapping
    public String listar(Model model) {
        List<PersonaEntity> lista = service.findAll();
        model.addAttribute("personas", lista);
        return "index";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("persona", new PersonaEntity());
        return "form";
    }

   @PostMapping("/guardar")
    public String guardar(@ModelAttribute("persona") PersonaEntity persona) {
        service.save(persona);
        return "redirect:/crud/personas/";
    }

    @GetMapping("/{id}/editar")
    public String formularioEditar(@PathVariable("id") Long id, Model model) {
        PersonaEntity persona = service.findById(id);
        model.addAttribute("persona", persona);
        return "form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        service.deleteById(id);
        return "redirect:/crud/personas/";
    }
}