package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class Emprestimo {
    private final BancoRepository bancoRepository;
    private final UsuarioRepository usuarioRepository;

    Emprestimo(BancoRepository bancoRepository, UsuarioRepository usuarioRepository){
        this.bancoRepository = bancoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/emprestimo")
    public String getEmprestimo(Model model) {
        List<Banco> bancos = bancoRepository.findAll();
        model.addAttribute("bancos", bancos);
        return "emprestimo";
    }
    @PostMapping("/emprestimo")
    public String postEmprestimo(@RequestParam Long bancoId, @RequestParam Integer valor, HttpSession session) {
        Usuario usuarioLogado = (Usuario) session.getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            return "redirect:/login";
        }
        Banco banco = bancoRepository.findById(bancoId).orElseThrow();
        Usuario usuario = usuarioRepository.findById(usuarioLogado.getId()).orElseThrow();
        banco.setEmprestimo(banco.getValor() - valor);
        usuario.setValor(usuario.getValor() + valor);
        usuarioRepository.save(usuario);
        bancoRepository.save(banco);
        return "redirect:/";
    }
    @GetMapping("/banco")
    public String getBanco() {
        return "banco";
    }
    @PostMapping("/banco")
    public String postBanco(@RequestParam String nome, Model model) {
        Banco banco = new Banco();
        banco.setNome(nome);
        bancoRepository.save(banco);
        model.addAttribute("nome", nome);
        return "redirect:/";
    }
    
}
