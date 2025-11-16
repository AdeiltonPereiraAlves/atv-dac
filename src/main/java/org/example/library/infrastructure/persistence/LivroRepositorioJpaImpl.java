package org.example.library.infrastructure.persistence;

import org.example.library.domain.repository.LivroRepositorio;
import org.springframework.stereotype.Repository;
import org.example.library.domain.model.Livro;

import java.util.List;
import java.util.Optional;

@Repository
public class LivroRepositorioJpaImpl implements LivroRepositorio {

    private final SpringDataLivroRepository repo;

    public LivroRepositorioJpaImpl(SpringDataLivroRepository repo) {
        this.repo = repo;
    }

    @Override
    public Livro salvar(Livro livro) {
        return repo.save(livro);
    }

    @Override
    public Optional<Livro> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return repo.findByIsbn(isbn);
    }

    @Override
    public List<Livro> listarTodos() {
        return repo.findAll();
    }

    @Override
    public void deletarPorId(Long id) {
        repo.deleteById(id);
    }

    @Override
    public boolean existePorIsbn(String isbn) {
        return repo.existsByIsbn(isbn);
    }

    @Override
    public boolean existePorId(Long id) {
        return repo.existsById(id);
    }
}
