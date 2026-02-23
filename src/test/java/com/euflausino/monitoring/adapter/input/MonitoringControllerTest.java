package com.euflausino.monitoring.adapter.input;

import com.euflausino.monitoring.application.entity.*;
import com.euflausino.monitoring.application.ports.input.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes para MonitoringController
 * Realiza testes de todos os endpoints de coleta de métricas do sistema:
 * - CPU, Disco, GPU, Sistema Operacional, Memória RAM e Rede
 * - Métricas atuais e históricas (por intervalo de data/hora)
 */
@WebMvcTest(MonitoringController.class)
@DisplayName("API de Monitoramento de Métricas do Sistema")
class MonitoringControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IViewCpuMetricInput cpuMetric;

    @MockBean
    private IViewDiscoMetricsInput discoMetric;

    @MockBean
    private IViewGpuMetricsInput gpuMetric;

    @MockBean
    private IViewOsMetricsInput osMetric;

    @MockBean
    private IViewRamMetricsInput ramMetric;

    @MockBean
    private IViewRedeMetricsInput redeMetric;

    @BeforeEach
    void setUp() {

        // Configurar mock de CPU
        CpuEntity cpuEntity = new CpuEntity();
        cpuEntity.setId("1");
        cpuEntity.setCoreFisica(4);
        cpuEntity.setCoreLogica(8);
        cpuEntity.setCpuUsage(45.5);
        cpuEntity.setTimestamp(LocalDateTime.now());

        when(cpuMetric.cpuMetrics()).thenReturn(cpuEntity);
        when(cpuMetric.findCpuByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(cpuEntity));

        // Configurar mock de Disco
        DiscoEntity discoEntity = new DiscoEntity();
        discoEntity.setId("1");
        discoEntity.setDisco("disk0");
        discoEntity.setTotalSpace(500L);
        discoEntity.setFreeSpace(200L);
        discoEntity.setRead(1000L);
        discoEntity.setWrite(500L);
        discoEntity.setTimestamp(LocalDateTime.now());

        when(discoMetric.discoMetrics()).thenReturn(discoEntity);
        when(discoMetric.findDiscoByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(discoEntity));

        // Configurar mock de GPU
        GpuEntity gpuEntity = new GpuEntity();
        gpuEntity.setId("1");
        gpuEntity.setGpuName("NVIDIA GeForce RTX 3060");
        gpuEntity.setVramSize(12L);
        gpuEntity.setTimestamp(LocalDateTime.now());

        when(gpuMetric.gpuMetrics()).thenReturn(gpuEntity);
        when(gpuMetric.findGpuByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(gpuEntity));

        // Configurar mock de SO
        OSEntity osEntity = new OSEntity();
        osEntity.setId("1");
        osEntity.setSystem("macOS");
        osEntity.setTimestamp(LocalDateTime.now());

        when(osMetric.osMetrics()).thenReturn(osEntity);
        when(osMetric.findOSByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(osEntity));

        // Configurar mock de RAM
        RamEntity ramEntity = new RamEntity();
        ramEntity.setId("1");
        ramEntity.setTotal(16L);
        ramEntity.setFree(5L);
        ramEntity.setSwapTotal(4L);
        ramEntity.setSwapUsed(1L);
        ramEntity.setTimestamp(LocalDateTime.now());

        when(ramMetric.ramMetrics()).thenReturn(ramEntity);
        when(ramMetric.findRamByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(ramEntity));

        // Configurar mock de Rede
        RedeEntity redeEntity = new RedeEntity();
        redeEntity.setId("1");
        redeEntity.setInterfaceRede("en0");
        redeEntity.setIp("192.168.1.100");
        redeEntity.setUpload(50L);
        redeEntity.setDownload(100L);
        redeEntity.setTimestamp(LocalDateTime.now());

        when(redeMetric.redeMetrics()).thenReturn(redeEntity);
        when(redeMetric.findRedeByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(List.of(redeEntity));
    }

    @Test
    @DisplayName("Deve retornar métrica atual de CPU com status 200")
    void testCpuMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/cpu"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.cpuUsage").isNumber());

        verify(cpuMetric, times(1)).cpuMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de CPU por período")
    void testCpuMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/cpu/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        verify(cpuMetric, times(1)).findCpuByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Deve retornar erro ao fornecer data inválida para CPU")
    void testCpuMetricComDataInvalida() throws Exception {
        mockMvc.perform(get("/metrics/cpu/timestamp")
                        .param("inicio", "data-invalida")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve retornar erro ao não fornecer parâmetros de data para CPU")
    void testCpuMetricSemParametros() throws Exception {
        mockMvc.perform(get("/metrics/cpu/timestamp"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve retornar métrica atual de Disco com status 200")
    void testDiscoMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/disco"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.disco").exists());

        verify(discoMetric, times(1)).discoMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de Disco por período")
    void testDiscoMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/disco/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));

        verify(discoMetric, times(1)).findDiscoByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Deve retornar métrica atual de GPU com status 200")
    void testGpuMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/gpu"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists());

        verify(gpuMetric, times(1)).gpuMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de GPU por período")
    void testGpuMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/gpu/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray());

        verify(gpuMetric, times(1)).findGpuByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Deve retornar métrica atual do SO com status 200")
    void testOsMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/os"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.system").value("macOS"));

        verify(osMetric, times(1)).osMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de SO por período")
    void testOsMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/os/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray());

        verify(osMetric, times(1)).findOSByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Deve retornar métrica atual de RAM com status 200")
    void testRamMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/ram"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.total").isNumber());

        verify(ramMetric, times(1)).ramMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de RAM por período")
    void testRamMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/ram/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray());

        verify(ramMetric, times(1)).findRamByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Deve retornar métrica atual de Rede com status 200")
    void testRedeMetricAtual() throws Exception {
        mockMvc.perform(get("/metrics/rede"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.ip").exists());

        verify(redeMetric, times(1)).redeMetrics();
    }

    @Test
    @DisplayName("Deve retornar lista de métricas de Rede por período")
    void testRedeMetricComTimestamp() throws Exception {
        mockMvc.perform(get("/metrics/rede/timestamp")
                        .param("inicio", "2026-01-01T00:00:00")
                        .param("fim", "2026-01-31T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray());

        verify(redeMetric, times(1)).findRedeByTimestamp(any(LocalDateTime.class), any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Todos os endpoints de métrica atual devem retornar status 200")
    void testTodosEndpointsAtualRetornam200() throws Exception {
        String[] endpoints = {
                "/metrics/cpu",
                "/metrics/disco",
                "/metrics/gpu",
                "/metrics/os",
                "/metrics/ram",
                "/metrics/rede"
        };

        for (String endpoint : endpoints) {
            mockMvc.perform(get(endpoint))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType("application/json"));
        }
    }

    @Test
    @DisplayName("Todos os endpoints de histórico devem aceitar parâmetros de data")
    void testTodosEndpointsTimestampAceitamParametros() throws Exception {
        String[] endpoints = {
                "/metrics/cpu/timestamp",
                "/metrics/disco/timestamp",
                "/metrics/gpu/timestamp",
                "/metrics/os/timestamp",
                "/metrics/ram/timestamp",
                "/metrics/rede/timestamp"
        };

        for (String endpoint : endpoints) {
            mockMvc.perform(get(endpoint)
                            .param("inicio", "2026-01-01T00:00:00")
                            .param("fim", "2026-01-31T23:59:59"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType("application/json"));
        }
    }

    @Test
    @DisplayName("Endpoints de timestamp sem parâmetros devem retornar 400")
    void testEndpointsTimestampSemParametrosRetornam400() throws Exception {
        String[] endpoints = {
                "/metrics/cpu/timestamp",
                "/metrics/disco/timestamp",
                "/metrics/gpu/timestamp",
                "/metrics/os/timestamp",
                "/metrics/ram/timestamp",
                "/metrics/rede/timestamp"
        };

        for (String endpoint : endpoints) {
            mockMvc.perform(get(endpoint))
                    .andExpect(status().isBadRequest());
        }
    }
}

