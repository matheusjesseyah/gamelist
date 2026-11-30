package br.com.gamelist.gamelist.controller;

// Importa a classe que representa os jogos.
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.gamelist.gamelist.model.Jogo;
import br.com.gamelist.gamelist.repository.JogoRepository;

// COMENTE AQUI
@Controller
public class JogoController {

    // COMENTE AQUI
    @Autowired
    private JogoRepository jogoRepository;

    // COMENTE AQUI.
    @GetMapping("/")
    public String inicio() {
        return "redirect:/jogos";
    }

    // COMENTE AQUI
    @GetMapping("/jogos")
    public String listar(Model model) {

        // COMENTE AQUI
        model.addAttribute("jogos", jogoRepository.findAll());

        // COMENTE AQUI
        return "index";
    }

    // COMENTE AQUI
    @GetMapping("/jogos/novo")
    public String novo(Model model) {

        //COMENTE AQUI
        model.addAttribute("jogo", new Jogo());

        // COMENTE AQUI
        return "formulario";
    }

    // COMENTE AQUI
    @PostMapping("/jogos/salvar")
    public String salvar(@ModelAttribute Jogo jogo) {

        // COMENTE AQUI
        jogoRepository.save(jogo);

        // COMENTE AQUI
        return "redirect:/jogos";
    }

    // COMENTE AQUI
    @GetMapping("/jogos/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        // COMENTE AQUI
        Jogo jogo = jogoRepository.findById(id).orElseThrow();

        // COMENTE AQUI
        model.addAttribute("jogo", jogo);

        // COMENTE AQUI
        return "formulario";
    }

    // COMENTE AQUI
    @GetMapping("/jogos/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        // COMENTE AQUI
        jogoRepository.deleteById(id);

        // COMENTE AQUI
        return "redirect:/jogos";
    }
}
