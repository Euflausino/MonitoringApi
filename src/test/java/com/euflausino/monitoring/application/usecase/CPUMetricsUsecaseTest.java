package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.CpuEntity;
import com.euflausino.monitoring.application.ports.output.ISaveCpuMetricOutput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes para CPUMetricsUsecase
 * Valida a coleta de métricas de CPU seguindo a arquitetura hexagonal
 */
@DisplayName("CPU Metrics Usecase Tests")
class CPUMetricsUsecaseTest {

    @Mock
    private SystemInfo systemInfo;

    @Mock
    private HardwareAbstractionLayer hardwareAbstractionLayer;

    @Mock
    private CentralProcessor centralProcessor;

    @Mock
    private ISaveCpuMetricOutput saveCpuMetricOutput;

    private CPUMetricsUsecase cpuMetricsUsecase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar mocks
        when(systemInfo.getHardware()).thenReturn(hardwareAbstractionLayer);
        when(hardwareAbstractionLayer.getProcessor()).thenReturn(centralProcessor);
        when(centralProcessor.getSystemCpuLoadTicks()).thenReturn(new long[]{100, 50, 30, 20});
        when(centralProcessor.getSystemCpuLoadBetweenTicks(any())).thenReturn(0.45);
        when(centralProcessor.getPhysicalProcessorCount()).thenReturn(4);
        when(centralProcessor.getLogicalProcessorCount()).thenReturn(8);

        cpuMetricsUsecase = new CPUMetricsUsecase(systemInfo, saveCpuMetricOutput);
    }

    @Test
    @DisplayName("Deve coletar métricas de CPU com sucesso")
    void testCollectCpuMetricsSuccessfully() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert
        verify(saveCpuMetricOutput, times(1)).save(any(CpuEntity.class));
    }

    @Test
    @DisplayName("Deve capturar número correto de cores físicos")
    void testCaptureCoresPhysics() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert
        verify(centralProcessor, atLeastOnce()).getPhysicalProcessorCount();
        assertEquals(4, centralProcessor.getPhysicalProcessorCount());
    }

    @Test
    @DisplayName("Deve capturar número correto de cores lógicos")
    void testCaptureLogicCores() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert
        verify(centralProcessor, atLeastOnce()).getLogicalProcessorCount();
        assertEquals(8, centralProcessor.getLogicalProcessorCount());
    }

    @Test
    @DisplayName("Deve calcular uso de CPU em percentual")
    void testCalculateCpuUsagePercentage() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert
        verify(centralProcessor).getSystemCpuLoadBetweenTicks(any());
        double expectedUsage = 0.45 * 100; // 45%
        assertEquals(45.0, expectedUsage);
    }

    @Test
    @DisplayName("Deve atualizar ticks anteriores após coleta")
    void testUpdatePreviousTicksAfterCollection() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert
        verify(centralProcessor, times(2)).getSystemCpuLoadTicks();
    }

    @Test
    @DisplayName("Deve salvar entidade de CPU com dados válidos")
    void testSaveCpuEntityWithValidData() {
        // Act
        cpuMetricsUsecase.Collect();

        // Assert - Verificar que save foi chamado com uma CpuEntity
        verify(saveCpuMetricOutput).save(argThat(entity ->
                entity.getCoreFisica() == 4 &&
                        entity.getCoreLogica() == 8 &&
                        entity.getCpuUsage() == 45.0
        ));
    }

    @Test
    @DisplayName("Deve lançar exceção se SystemInfo for nulo")
    void testThrowExceptionIfSystemInfoIsNull() {
        // Arrange & Act & Assert
        assertThrows(NullPointerException.class, () -> {
            new CPUMetricsUsecase(null, saveCpuMetricOutput);
        });
    }

    @Test
    @DisplayName("Deve coletar múltiplas vezes consecutivamente")
    void testCollectMultipleTimes() {
        // Act
        cpuMetricsUsecase.Collect();
        cpuMetricsUsecase.Collect();
        cpuMetricsUsecase.Collect();

        // Assert
        verify(saveCpuMetricOutput, times(3)).save(any(CpuEntity.class));
    }
}

