package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;



@Controller
public class Transferir {
    public final UsuarioRepository usuarioRepository;

    Transferir(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }
    @GetMapping("/transferir")
    public String getTransferir(Model model) {
        List<Usuario> usuarios = usuarioRepository.findAll();
        model.addAttribute("usuarios", usuarios);
        return "transferir";
    }
    @PostMapping("/transferir")
    public String postMethodName(@RequestParam Long destinatarioId, @RequestParam Integer valor, HttpSession session) {
        Usuario usuarioLogado = (Usuario) session.getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            return "redirect:/login";
        }
        Usuario usuario = usuarioRepository.findById(usuarioLogado.getId()).orElseThrow();
        Usuario outroUsuario = usuarioRepository.findById(destinatarioId).orElseThrow();
        usuario.setValor(usuario.getValor() - valor);
        outroUsuario.setValor(outroUsuario.getValor() + valor);
        usuarioRepository.save(usuario);
        usuarioRepository.save(outroUsuario);
        return "redirect:/";
    }
    
}
