package com.example.demo.repository;

import com.example.demo.model.Livro;
import com.example.demo.projections.LivroResumoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro,Long> {

    @Query("""
            SELECT l
            FROM Livro l
            WHERE l.categoria = :cat
            AND l.preco < :preco
            """)
    List<Livro> buscarLivroAbaixoDeLimiteDePreco(@Param("cat") String categoria,
                                                 @Param("preco")BigDecimal preco);

    @Query(value = """
            SELECT id
                , titulo
                , preco
                , categoria
                , autores_id 
                FROM livro 
                WHERE preco < :preco""",
            nativeQuery = true)
    List<Livro> buscarCamposExplicitamente(@Param("preco") BigDecimal preco);


    @Query("""
            SELECT l
            FROM Livro l
            JOIN FETCH l.autores a
            WHERE a.nacionalidade = :nac
            """)
    List<Livro> buscarLivrosPorNacionalidadeDoAutor(
            @Param("nac") String nacionalidade);

    @Query("""
            SELECT 
                l.titulo as titulo
                , l.categoria as categoria
                FROM Livro l
            """)
    List<LivroResumoProjection> buscarResumoLivro();
}
