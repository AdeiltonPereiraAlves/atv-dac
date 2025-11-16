package org.example.library.domain.repository;

import org.example.library.domain.model.Livro;
import java.util.Optional;
import java.util.List;






public interface LivroRepositorio {
    Livro salvar(Livro livro);
    Optional<Livro> buscarPorId(Long id);
    Optional<Livro> buscarPorIsbn(String isbn);
    List<Livro> listarTodos();
    void deletarPorId(Long id);
    boolean existePorIsbn(String isbn);
    boolean existePorId(Long id);
}