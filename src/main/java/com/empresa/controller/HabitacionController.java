package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.HabitacionGraficoDTO;
import com.empresa.entity.Habitacion;
import com.empresa.service.HabitacionService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/habitacion")
@CrossOrigin(originPatterns = { AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_VERCEL })
@RequiredArgsConstructor
public class HabitacionController {

    private final HabitacionService service;

    @GetMapping
    public ResponseEntity<List<Habitacion>> lista() {
        return ResponseEntity.ok(service.listaHabitacion());
    }

    @GetMapping("/consultaDinamica")
    public ResponseEntity<List<Habitacion>> consultaDinamica(
            @RequestParam(name = "tipo", required = false, defaultValue = "-1") int tipo,
            @RequestParam(name = "estado", required = false, defaultValue = "-1") int estado) {
        return ResponseEntity.ok(service.consultaDinamica(tipo, estado));
    }

    @GetMapping("/grafico/tipo")
    public ResponseEntity<List<HabitacionGraficoDTO>> graficoTipo() {
        return ResponseEntity.ok(service.cantidadPorTipo());
    }

    @GetMapping("/grafico/estado")
    public ResponseEntity<List<HabitacionGraficoDTO>> graficoEstado() {
        return ResponseEntity.ok(service.cantidadPorEstado());
    }

    @GetMapping("/grafico/piso")
    public ResponseEntity<List<HabitacionGraficoDTO>> graficoPiso() {
        return ResponseEntity.ok(service.cantidadPorPiso());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Habitacion> buscaPorId(@PathVariable int id) {
        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Habitacion> registra(@RequestBody Habitacion obj) {
        return ResponseEntity.ok(service.insertaActualizaHabitacion(obj));
    }

    @PutMapping
    public ResponseEntity<Habitacion> actualiza(@RequestBody Habitacion obj) {
        return ResponseEntity.ok(service.insertaActualizaHabitacion(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaHabitacion(id);
        return ResponseEntity.ok().build();
    }
}
