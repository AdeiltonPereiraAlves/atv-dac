package br.com.dac.biblioteca.aplicacao.servico;


import org.example.library.application.service.LivroServico;
import org.example.library.domain.model.Livro;
import org.example.library.domain.repository.LivroRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibraryApplicationTest {

    @Mock
    private LivroRepositorio repositorio;

    @InjectMocks
    private LivroServico servico;

    private Livro livro;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        livro = new Livro("Título Teste", "Autor Teste", "ISBN-123", 2020, 5);
        livro.setId(1L);
    }

    @Test
    void deveCadastrarLivroQuandoIsbnNaoExiste() {
        when(repositorio.existePorIsbn("ISBN-123")).thenReturn(false);
        when(repositorio.salvar(any(Livro.class))).thenAnswer(inv -> {
            Livro l = inv.getArgument(0);
            l.setId(1L);
            return l;
        });

        Livro salvo = servico.cadastrar(livro);

        assertNotNull(salvo.getId());
        verify(repositorio).salvar(any(Livro.class));
    }

    @Test
    void naoDeveCadastrarSeIsbnExistir() {
        when(repositorio.existePorIsbn("ISBN-123")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> servico.cadastrar(livro));
        verify(repositorio, never()).salvar(any());
    }

    @Test
    void deveListarTodos() {
        when(repositorio.listarTodos()).thenReturn(List.of(livro));
        List<Livro> lista = servico.listarTodos();
        assertEquals(1, lista.size());
        verify(repositorio).listarTodos();
    }

    @Test
    void deveBuscarPorId() {
        when(repositorio.buscarPorId(1L)).thenReturn(Optional.of(livro));
        Optional<Livro> op = servico.buscarPorId(1L);
        assertTrue(op.isPresent());
        assertEquals("ISBN-123", op.get().getIsbn());
    }

    @Test
    void deveAtualizarQuandoExistirEIsbnValido() {
        Livro novo = new Livro("Titulo Novo", "Autor Novo", "ISBN-456", 2021, 3);
        when(repositorio.buscarPorId(1L)).thenReturn(Optional.of(livro));
        when(repositorio.existePorIsbn("ISBN-456")).thenReturn(false);
        when(repositorio.salvar(any(Livro.class))).thenAnswer(inv -> inv.getArgument(0));

        Livro atualizado = servico.atualizar(1L, novo);
        assertEquals("Titulo Novo", atualizado.getTitulo());
        assertEquals("ISBN-456", atualizado.getIsbn());
    }

    @Test
    void naoDeveAtualizarSeIsbnJaExistir() {
        Livro novo = new Livro("Titulo Novo", "Autor Novo", "ISBN-789", 2021, 3);
        when(repositorio.buscarPorId(1L)).thenReturn(Optional.of(livro));
        when(repositorio.existePorIsbn("ISBN-789")).thenReturn(true);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> servico.atualizar(1L, novo));
        assertTrue(ex.getMessage().contains("ISBN"));
    }

    @Test
    void deveRemoverQuandoExistir() {
        when(repositorio.existePorId(1L)).thenReturn(true);
        doNothing().when(repositorio).deletarPorId(1L);

        servico.remover(1L);
        verify(repositorio).deletarPorId(1L);
    }

    @Test
    void naoDeveRemoverQuandoNaoExistir() {
        when(repositorio.existePorId(1L)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> servico.remover(1L));
        verify(repositorio, never()).deletarPorId(1L);
    }
}
