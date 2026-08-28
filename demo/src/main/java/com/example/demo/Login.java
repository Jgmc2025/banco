package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;



@Controller
public class Login {
    private final UsuarioRepository usuarioRepository;

    Login(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }
    @GetMapping("/login")
    public String getLogin() {
        return "login";
    }
    @PostMapping("/login")
    public String postLogin(@RequestParam("email") String email,
                            @RequestParam("senha") String senha,
                            HttpSession session,
                            Model model) {
        Usuario usuario = usuarioRepository.findByEmail(email);

        if (usuario == null || !usuario.getSenha().equals(senha)) {
            System.out.println("Falhou na validação");
            model.addAttribute("erro", "Email ou senha inválidos");
            return "login";
        }

        System.out.println("Login OK, redirecionando");
        session.setAttribute("usuarioLogado", usuario);
        return "redirect:/acesso";
    }
}
