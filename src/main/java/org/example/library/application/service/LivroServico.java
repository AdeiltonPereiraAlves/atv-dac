package org.example.library.application.service;


import org.example.library.domain.model.Livro;
import org.example.library.domain.repository.LivroRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LivroServico {

    private final LivroRepositorio livroRepositorio;

    public LivroServico(LivroRepositorio livroRepositorio) {
        this.livroRepositorio = livroRepositorio;
    }

    @Transactional
    public Livro cadastrar(Livro livro) {
        if (livroRepositorio.existePorIsbn(livro.getIsbn())) {
            throw new IllegalArgumentException("ISBN já cadastrado");
        }
        return livroRepositorio.salvar(livro);
    }

    @Transactional(readOnly = true)
    public List<Livro> listarTodos() {
        return livroRepositorio.listarTodos();
    }

    @Transactional(readOnly = true)
    public Optional<Livro> buscarPorId(Long id) {
        return livroRepositorio.buscarPorId(id);
    }

    @Transactional(readOnly = true)
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return livroRepositorio.buscarPorIsbn(isbn);
    }

    @Transactional
    public Livro atualizar(Long id, Livro dados) {
        var existente = livroRepositorio.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado"));
        // se tentar alterar ISBN para um já existente e diferente do atual
        if (!existente.getIsbn().equals(dados.getIsbn()) && livroRepositorio.existePorIsbn(dados.getIsbn())) {
            throw new IllegalArgumentException("ISBN informado já existe");
        }

        existente.setTitulo(dados.getTitulo());
        existente.setAutor(dados.getAutor());
        existente.setIsbn(dados.getIsbn());
        existente.setAnoPublicacao(dados.getAnoPublicacao());
        existente.setQuantidadeEstoque(dados.getQuantidadeEstoque());

        return livroRepositorio.salvar(existente);
    }

    @Transactional
    public void remover(Long id) {
        if (!livroRepositorio.existePorId(id)) {
            throw new IllegalArgumentException("Livro não encontrado para remoção");
        }
        livroRepositorio.deletarPorId(id);
    }
}