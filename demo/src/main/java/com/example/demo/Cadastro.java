package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Cadastro {
    private final UsuarioRepository usuarioRepository;

    Cadastro(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    @GetMapping("/cadastro")
    public String getCadastro() {
        return "cadastro";
    }
    @PostMapping("/cadastro")
    public String postCadastro(@RequestParam("email") String email, @RequestParam("senha") String senha, @RequestParam("nome") String nome, Model model) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setNome(nome);
        usuarioRepository.save(usuario);
        model.addAttribute("email", email);
        model.addAttribute("senha", senha);
        model.addAttribute("nome", nome);
        return "redirect:/";
    }
}