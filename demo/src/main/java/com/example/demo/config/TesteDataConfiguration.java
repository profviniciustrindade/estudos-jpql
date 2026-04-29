package com.example.demo.config;

import com.example.demo.model.Autores;
import com.example.demo.model.Livro;
import com.example.demo.projections.LivroResumoProjection;
import com.example.demo.repository.AutorRepository;
import com.example.demo.repository.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class TesteDataConfiguration {

    @Bean
    public CommandLineRunner popularBancoETestarQueries(
            AutorRepository autoresRepository,
            LivroRepository livroRepository) {

        return args -> {
            System.out.println("--- INICIANDO CARGA DE DADOS ---");

            // 1. Criando e salvando os Autores
            Autores tolkien = new Autores(null, "J.R.R. Tolkien", "Inglesa", null);
            Autores machado = new Autores(null, "Machado de Assis", "Brasileira", null);

            autoresRepository.saveAll(List.of(tolkien, machado));

            // 2. Criando e salvando os Livros
            Livro hobbit = new Livro(null, "O Hobbit", "Fantasia", new BigDecimal("45.90"), LocalDate.of(1937, 9, 21), tolkien);
            Livro senhorAneis = new Livro(null, "O Senhor dos Anéis", "Fantasia", new BigDecimal("120.00"), LocalDate.of(1954, 7, 29), tolkien);
            Livro domCasmurro = new Livro(null, "Dom Casmurro", "Romance", new BigDecimal("30.50"), LocalDate.of(1899, 1, 1), machado);

            livroRepository.saveAll(List.of(hobbit, senhorAneis, domCasmurro));

            System.out.println("--- DADOS INSERIDOS COM SUCESSO ---");


            // =========================================================
            // 3. TESTANDO AS SUAS QUERIES DIRETAMENTE AQUI
            // =========================================================

            System.out.println("\n>>> TESTE 1: Livros de Fantasia abaixo de R$ 50,00");
            List<Livro> livrosBaratos = livroRepository.buscarLivroAbaixoDeLimiteDePreco("Fantasia", new BigDecimal("50.00"));
            livrosBaratos.forEach(l -> System.out.println(" - " + l.getTitulo() + " (R$ " + l.getPreco() + ")"));

            System.out.println("\n>>> TESTE 2: Livros de Autores de Nacionalidade Brasileira");
            List<Livro> livrosBR = livroRepository.buscarLivrosPorNacionalidadeDoAutor("Brasileira");
            livrosBR.forEach(l -> System.out.println(" - " + l.getTitulo() + " (Autor: " + l.getAutores().getNome() + ")"));

            System.out.println("\n>>> TESTE 3: Resumo dos Livros (Projeção)");
            List<LivroResumoProjection> resumos = livroRepository.buscarResumoLivro();
            resumos.forEach(r -> System.out.println(" - Título: " + r.getTitulo() + " | Categoria: " + r.getCategoria()));

            System.out.println("\n--- TESTES FINALIZADOS ---");
        };
    }
}