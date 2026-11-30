package br.com.gamelist.gamelist.repository;

// Importa a classe que representa os jogos.
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gamelist.gamelist.model.Jogo;

//
public interface JogoRepository extends JpaRepository<Jogo, Long> {

}
