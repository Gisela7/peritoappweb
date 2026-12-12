package br.com.peritoapp.service;

import br.com.peritoapp.model.Alvara;
import br.com.peritoapp.repository.AlvaraRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlvaraServiceTest {

    @Mock
    private AlvaraRepository alvaraRepository;

    @InjectMocks
    private AlvaraService alvaraService;

    private Alvara alvara;

    @BeforeEach
    void setUp() {
        alvara = new Alvara();
        alvara.setNome("João da Silva");
        alvara.setTipo("Periculosidade");
        alvara.setProcesso("0000000-00.2026.0.00.0000");
        alvara.setValor(1500.00);
        alvara.setDataAlvara(LocalDate.of(2026, 12, 12));
        alvara.setPago(false);
    }

    @Test
    void deveSalvarAlvaraValido() {
        when(alvaraRepository.save(alvara)).thenReturn(alvara);

        Alvara resultado = alvaraService.salvar(alvara);

        assertNotNull(resultado);
        assertEquals("João da Silva", resultado.getNome());
        verify(alvaraRepository).save(alvara);
    }

    @Test
    void naoDeveSalvarAlvaraNulo() {

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(null));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraSemNome() {
        alvara.setNome("");

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraSemTipo() {
        alvara.setTipo("");

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraSemProcesso() {
        alvara.setProcesso("");

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraComValorInvalido() {
        alvara.setValor(0.0);

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraComValorNegativo() {

        alvara.setValor(-100.00);

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void naoDeveSalvarAlvaraSemData() {
        alvara.setDataAlvara(null);

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.salvar(alvara));

        verify(alvaraRepository, never()).save(any());
    }

    @Test
    void deveListarTodosOsAlvaras() {
        when(alvaraRepository.findAll()).thenReturn(List.of(alvara));

        List<Alvara> resultado = alvaraService.listarTodos();

        assertEquals(1, resultado.size());
        verify(alvaraRepository).findAll();
    }

    @Test
    void deveExcluirAlvaraExistente() {
        when(alvaraRepository.findById(1)).thenReturn(Optional.of(alvara));

        alvaraService.excluir(1);

        verify(alvaraRepository).delete(alvara);
    }

    @Test
    void naoDeveExcluirAlvaraInexistente() {
        when(alvaraRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> alvaraService.excluir(99));

        verify(alvaraRepository, never()).delete(any());
    }
}