//package br.com.gamelist.gamelist.repository;

// Importa a classe que representa os jogos.
//import java.util.List;

//import org.springframework.data.jpa.repository.JpaRepository;

//import br.com.gamelist.gamelist.model.Jogo;

//
//public interface JogoRepository extends JpaRepository<Jogo, Long> {
   // List<Jogo> findByTituloContainingIgnoreCase(String titulo);
   // List<Jogo> findByPlataforma(String plataforma);
   // List<Jogo> findByTituloContainingIgnoreCaseAndPlataforma(
   //     String titulo, String plataforma);
//}


package br.com.gamelist.gamelist.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gamelist.gamelist.model.Jogo;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

    @Query("""
        SELECT j FROM Jogo j
        WHERE
            (:busca IS NULL OR :busca = ''
            OR LOWER(j.titulo) LIKE LOWER(CONCAT('%', :busca, '%')))
        AND
            (:plataforma IS NULL OR :plataforma = ''
            OR j.plataforma = :plataforma)
        AND
            (:status IS NULL OR :status = ''
            OR j.status = :status)
    """)
    List<Jogo> filtrar(
            @Param("busca") String busca,
            @Param("plataforma") String plataforma,
            @Param("status") String status,
            Sort sort
    );
}
