package com.euflausino.monitoring.adapter.input;

import com.euflausino.monitoring.adapter.input.dto.cpu.CpuInputDTO;
import com.euflausino.monitoring.adapter.input.dto.cpu.mapper.CpuInputMapper;
import com.euflausino.monitoring.adapter.input.dto.disco.DiscoInputDTO;
import com.euflausino.monitoring.adapter.input.dto.disco.mapper.DiscoInputMapper;
import com.euflausino.monitoring.adapter.input.dto.gpu.GpuInputDTO;
import com.euflausino.monitoring.adapter.input.dto.gpu.mapper.GpuInputMapper;
import com.euflausino.monitoring.adapter.input.dto.os.OsInputDTO;
import com.euflausino.monitoring.adapter.input.dto.os.mapper.OsInputMapper;
import com.euflausino.monitoring.adapter.input.dto.ram.RamInputDTO;
import com.euflausino.monitoring.adapter.input.dto.ram.mapper.RamInputMapper;
import com.euflausino.monitoring.adapter.input.dto.rede.RedeInputDTO;
import com.euflausino.monitoring.adapter.input.dto.rede.mapper.RedeInputMapper;
import com.euflausino.monitoring.application.ports.input.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/metrics")
public class MonitoringController {

    private final IViewCpuMetricInput cpuMetric;
    private final IViewDiscoMetricsInput discoMetric;
    private final IViewGpuMetricsInput gpuMetric;
    private final IViewOsMetricsInput osMetric;
    private final IViewRamMetricsInput ramMetric;
    private final IViewRedeMetricsInput redeMetric;

    public MonitoringController(IViewCpuMetricInput cpuMetric, IViewDiscoMetricsInput discoMetric, IViewGpuMetricsInput gpuMetric, IViewOsMetricsInput osMetric, IViewRamMetricsInput ramMetric, IViewRedeMetricsInput redeMetric) {
        this.cpuMetric = cpuMetric;
        this.discoMetric = discoMetric;
        this.gpuMetric = gpuMetric;
        this.osMetric = osMetric;
        this.ramMetric = ramMetric;
        this.redeMetric = redeMetric;
    }

    @GetMapping("/cpu")
    public ResponseEntity<CpuInputDTO> cpuMetric(){
        return ResponseEntity.ok().body(CpuInputMapper.toCpuDto(cpuMetric.cpuMetrics()));
    }

    @GetMapping("/cpu/timestamp")
    public ResponseEntity<List<CpuInputDTO>> cpuMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(CpuInputMapper.toCpuDto(cpuMetric.findCpuByTimestamp(inicio, fim)));
    }

    @GetMapping("/disco")
    public ResponseEntity<DiscoInputDTO> discoMetric(){
        return ResponseEntity.ok().body(DiscoInputMapper.toDiscoDTO(discoMetric.discoMetrics()));
    }

    @GetMapping("/disco/timestamp")
    public ResponseEntity<List<DiscoInputDTO>> discoMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(DiscoInputMapper.toDiscoDto(discoMetric.findDiscoByTimestamp(inicio, fim)));
    }

    @GetMapping("/gpu")
    public ResponseEntity<GpuInputDTO> gpuMetric(){
        return ResponseEntity.ok().body(GpuInputMapper.toGpuDTO(gpuMetric.gpuMetrics()));
    }

    @GetMapping("/gpu/timestamp")
    public ResponseEntity<List<GpuInputDTO>> gpuMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(GpuInputMapper.toGpuDto(gpuMetric.findGpuByTimestamp(inicio, fim)));
    }

    @GetMapping("/os")
    public ResponseEntity<OsInputDTO> osMetric(){
        return ResponseEntity.ok().body(OsInputMapper.toOsDTO(osMetric.osMetrics()));
    }

    @GetMapping("/os/timestamp")
    public ResponseEntity<List<OsInputDTO>> osMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(OsInputMapper.toOsDto(osMetric.findOSByTimestamp(inicio, fim)));
    }

    @GetMapping("/ram")
    public ResponseEntity<RamInputDTO> ramMetric(){
        return ResponseEntity.ok().body(RamInputMapper.toRamDTO(ramMetric.ramMetrics()));
    }

    @GetMapping("/ram/timestamp")
    public ResponseEntity<List<RamInputDTO>> ramMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(RamInputMapper.toRamDto(ramMetric.findRamByTimestamp(inicio, fim)));
    }

    @GetMapping("/rede")
    public ResponseEntity<RedeInputDTO> redeMetric(){
        return ResponseEntity.ok().body(RedeInputMapper.toRedeDTO(redeMetric.redeMetrics()));
    }

    @GetMapping("/rede/timestamp")
    public ResponseEntity<List<RedeInputDTO>> redeMetricTimestamp(@RequestParam("inicio") LocalDateTime inicio, @RequestParam("fim") LocalDateTime fim) {
        return ResponseEntity.ok().body(RedeInputMapper.toRedeDto(redeMetric.findRedeByTimestamp(inicio, fim)));
    }

}
