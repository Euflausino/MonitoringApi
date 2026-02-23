package com.euflausino.monitoring.adapter.output.cpu;

import com.euflausino.monitoring.adapter.output.cpu.mapper.CpuMapperOutput;
import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.application.entity.CpuEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes para CpuImpl (Output Adapter)
 * Valida a persistência e consulta de métricas de CPU
 */
@DisplayName("CPU Output Adapter Tests")
class CpuImplTest {

    @Mock
    private CpuRepository cpuRepository;

    private CpuImpl cpuImpl;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cpuImpl = new CpuImpl(cpuRepository);
    }

    @Test
    @DisplayName("Deve salvar métrica de CPU no repositório")
    void testSaveCpuMetric() {
        // Arrange
        CpuEntity cpuEntity = new CpuEntity();
        cpuEntity.setId("1");
        cpuEntity.setCoreFisica(4);
        cpuEntity.setCoreLogica(8);
        cpuEntity.setCpuUsage(45.5);
        cpuEntity.setTimestamp(LocalDateTime.now());

        // Act
        cpuImpl.save(cpuEntity);

        // Assert
        verify(cpuRepository, times(1)).save(any(CpuEntityJpa.class));
    }

    @Test
    @DisplayName("Deve encontrar a métrica de CPU mais recente")
    void testFindLatestCpuMetric() {
        // Arrange
        CpuEntityJpa cpuEntityJpa = new CpuEntityJpa();
        cpuEntityJpa.setId("1");
        cpuEntityJpa.setCoreFisica(4);
        cpuEntityJpa.setCoreLogica(8);
        cpuEntityJpa.setCpuUsage(45.5);
        cpuEntityJpa.setTimestamp(LocalDateTime.now());

        when(cpuRepository.findTopByOrderByTimestampDesc())
                .thenReturn(Optional.of(cpuEntityJpa));

        // Act
        CpuEntity result = cpuImpl.findLatest();

        // Assert
        assertNotNull(result);
        assertEquals(4, result.getCoreFisica());
        assertEquals(8, result.getCoreLogica());
        verify(cpuRepository, times(1)).findTopByOrderByTimestampDesc();
    }

    @Test
    @DisplayName("Deve lançar exceção quando métrica de CPU não encontrada")
    void testThrowExceptionWhenCpuMetricNotFound() {
        // Arrange
        when(cpuRepository.findTopByOrderByTimestampDesc())
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(MetricaNaoEncontradaException.class, () -> cpuImpl.findLatest());
    }

    @Test
    @DisplayName("Deve encontrar métricas de CPU por intervalo de data")
    void testFindCpuMetricsByDateRange() {
        // Arrange
        LocalDateTime inicio = LocalDateTime.of(2026, 1, 1, 0, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2026, 1, 31, 23, 59, 59);

        CpuEntityJpa cpu1 = new CpuEntityJpa();
        cpu1.setId("1");
        cpu1.setTimestamp(LocalDateTime.of(2026, 1, 15, 10, 0, 0));

        CpuEntityJpa cpu2 = new CpuEntityJpa();
        cpu2.setId("2");
        cpu2.setTimestamp(LocalDateTime.of(2026, 1, 20, 15, 30, 0));

        when(cpuRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim))
                .thenReturn(List.of(cpu1, cpu2));

        // Act
        List<CpuEntity> result = cpuImpl.findByTimestamp(inicio, fim);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(cpuRepository, times(1))
                .findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando nenhuma métrica encontrada no período")
    void testReturnEmptyListWhenNoMetricsFoundInRange() {
        // Arrange
        LocalDateTime inicio = LocalDateTime.of(2026, 1, 1, 0, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2026, 1, 31, 23, 59, 59);

        when(cpuRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim))
                .thenReturn(List.of());

        // Act
        List<CpuEntity> result = cpuImpl.findByTimestamp(inicio, fim);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Deve salvar múltiplas métricas de CPU")
    void testSaveMultipleCpuMetrics() {
        // Arrange
        CpuEntity cpu1 = new CpuEntity("1", 4, 8, 45.5, LocalDateTime.now());
        CpuEntity cpu2 = new CpuEntity("2", 4, 8, 50.0, LocalDateTime.now().plusHours(1));
        CpuEntity cpu3 = new CpuEntity("3", 4, 8, 55.5, LocalDateTime.now().plusHours(2));

        // Act
        cpuImpl.save(cpu1);
        cpuImpl.save(cpu2);
        cpuImpl.save(cpu3);

        // Assert
        verify(cpuRepository, times(3)).save(any(CpuEntityJpa.class));
    }

    @Test
    @DisplayName("Deve usar mapper correto ao salvar")
    void testUseCpuMapperOutputWhenSaving() {
        // Arrange
        CpuEntity cpuEntity = new CpuEntity();
        cpuEntity.setCoreFisica(4);
        cpuEntity.setCoreLogica(8);

        // Act
        cpuImpl.save(cpuEntity);

        // Assert - Verificar que o mapper foi utilizado (indiretamente via save)
        verify(cpuRepository, times(1)).save(any(CpuEntityJpa.class));
    }

    @Test
    @DisplayName("Deve encontrar métricas CPU com filtro de data inicial inclusiva")
    void testFindCpuMetricsWithInclusiveStartDate() {
        // Arrange
        LocalDateTime inicio = LocalDateTime.of(2026, 1, 1, 0, 0, 0);
        LocalDateTime fim = LocalDateTime.of(2026, 1, 31, 23, 59, 59);

        CpuEntityJpa cpuOnBoundary = new CpuEntityJpa();
        cpuOnBoundary.setTimestamp(inicio);

        when(cpuRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim))
                .thenReturn(List.of(cpuOnBoundary));

        // Act
        List<CpuEntity> result = cpuImpl.findByTimestamp(inicio, fim);

        // Assert
        assertEquals(1, result.size());
        assertTrue(result.stream().anyMatch(cpu ->
            cpu.getTimestamp().equals(inicio)
        ));
    }
}

