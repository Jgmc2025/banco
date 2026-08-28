package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class DeletarConta {
    private final UsuarioRepository usuarioRepository;

    DeletarConta(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/deletar/{id}")
    public String getDeletar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow();
        model.addAttribute("usuario", usuario);
        return "deletar";
    }
    @PostMapping("/deletar/{id}")
    public String postDeletar(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
        return "redirect:/";
    }
    
}
