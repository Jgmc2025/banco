package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlterarDados {
    private final UsuarioRepository usuarioRepository;

    AlterarDados(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/alterardados/{id}")
    public String getAlterar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow();
        model.addAttribute("usuario", usuario);
        return "alterar";
    }
    @PostMapping("/alterardados/{id}")
    public String postAlterar(@PathVariable Long id, @RequestParam("email") String email, @RequestParam("senha") String senha, @RequestParam("nome") String nome) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow();
        usuario.setEmail(email);
        usuario.setNome(nome);
        usuario.setSenha(senha);
        usuarioRepository.save(usuario);
        return "redirect:/";
    }
}
