package br.com.gamelist.gamelist.controller;

// Importa a classe que representa os jogos.
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    /*
     * @GetMapping("/jogos")
     * public String listar(
     * 
     * @RequestParam(value = "busca", required = false) String busca,
     * 
     * @RequestParam(value = "plataforma", required = false) String plataforma,
     * Model model) {
     * 
     * // Busca por título e plataforma simultaneamente
     * if (busca != null && !busca.isBlank()
     * && plataforma != null && !plataforma.isBlank()) {
     * 
     * model.addAttribute("jogos",
     * jogoRepository.findByTituloContainingIgnoreCaseAndPlataforma(busca,
     * plataforma));
     * 
     * }
     * 
     * // Busca somente por título
     * else if (busca != null && !busca.isBlank()) {
     * 
     * model.addAttribute("jogos",
     * jogoRepository.findByTituloContainingIgnoreCase(busca));
     * 
     * }
     * 
     * // Filtra somente por plataforma
     * else if (plataforma != null && !plataforma.isBlank()) {
     * 
     * model.addAttribute("jogos",
     * jogoRepository.findByPlataforma(plataforma));
     * 
     * }
     * 
     * // Sem filtros: mostra todos os jogos
     * else {
     * 
     * model.addAttribute("jogos",
     * jogoRepository.findAll(Sort.by("nota").descending()));
     * }
     * 
     * model.addAttribute("busca", busca);
     * model.addAttribute("plataformaSelecionada", plataforma);
     * 
     * // COMENTE AQUI
     * //model.addAttribute("jogos", jogoRepository.findAll());
     * 
     * // COMENTE AQUI
     * return "index";
     * }
     * 
     * 
     */

    @GetMapping("/jogos")
    public String listar(

            @RequestParam(value = "busca", required = false) String busca,

            @RequestParam(value = "plataforma", required = false) String plataforma,

            @RequestParam(value = "status", required = false) String status,

            Model model) {

        // Ordena os jogos da maior nota para a menor.
        Sort ordenacao = Sort.by(Sort.Direction.DESC, "nota");

        // Busca e aplica os filtros selecionados.
        model.addAttribute("jogos",
                jogoRepository.filtrar(busca, plataforma, status, ordenacao));

        // Mantém os valores selecionados na tela.
        model.addAttribute("busca", busca);
        model.addAttribute("plataformaSelecionada", plataforma);
        model.addAttribute("statusSelecionado", status);

        return "index";
    }

    // COMENTE AQUI
    @GetMapping("/jogos/novo")
    public String novo(Model model) {

        // COMENTE AQUI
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
