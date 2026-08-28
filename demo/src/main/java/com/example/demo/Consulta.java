package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Consulta {
    private final UsuarioRepository usuarioRepository;
    private final BancoRepository bancoRepository;

    Consulta(UsuarioRepository usuarioRepository, BancoRepository bancoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.bancoRepository = bancoRepository;
    }
    @GetMapping("/")
    public String getConsulta(Model model) {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<Banco> bancos = bancoRepository.findAll();
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("bancos", bancos);
    return "consulta";
    }
}
