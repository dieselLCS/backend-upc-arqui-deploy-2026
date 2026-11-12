package com.empresa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.DataCatalogo;
import com.empresa.service.DataCatalogoService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class UtilController {

	private final DataCatalogoService dataCatalogoService;

	@GetMapping("/listaTipoHabitacion")
	@ResponseBody
	public List<DataCatalogo> listaTipoHabitacion() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_TIPO_HABITACION);
	}

	@GetMapping("/listaEstadoHabitacion")
	@ResponseBody
	public List<DataCatalogo> listaEstadoHabitacion() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_ESTADO_HABITACION);
	}

	@GetMapping("/listaEstadoReserva")
	@ResponseBody
	public List<DataCatalogo> listaEstadoReserva() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_ESTADO_RESERVA);
	}

	@GetMapping("/listaMetodoPago")
	@ResponseBody
	public List<DataCatalogo> listaMetodoPago() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_04_METODO_PAGO);
	}

	@GetMapping("/listaTipoServicioHotel")
	@ResponseBody
	public List<DataCatalogo> listaTipoServicioHotel() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_TIPO_SERVICIO_HOTEL);
	}

	@GetMapping("/listaEstadoEstancia")
	@ResponseBody
	public List<DataCatalogo> listaEstadoEstancia() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_06_ESTADO_ESTANCIA);
	}

	@GetMapping("/listaTipoHuesped")
	@ResponseBody
	public List<DataCatalogo> listaTipoHuesped() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_07_TIPO_HUESPED);
	}
}