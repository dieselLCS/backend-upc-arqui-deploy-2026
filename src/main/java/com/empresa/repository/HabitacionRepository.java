package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.dto.HabitacionGraficoDTO;
import com.empresa.entity.Habitacion;

public interface HabitacionRepository extends JpaRepository<Habitacion, Integer> {

	@Query("""
		    select e from Habitacion e
		    where (:tipo = -1 or e.tipoHabitacion.idDataCatalogo = :tipo)
		      and (:estado = -1 or e.estadoHabitacion.idDataCatalogo = :estado)
		    order by e.idHabitacion asc
		    """)
	List<Habitacion> consultaDinamica(@Param("tipo") int tipo,
							          @Param("estado") int estado);

	@Query("SELECT new com.empresa.dto.HabitacionGraficoDTO(h.tipoHabitacion.descripcion, COUNT(h)) " +
	       "FROM Habitacion h GROUP BY h.tipoHabitacion.descripcion ORDER BY COUNT(h) DESC")
	List<HabitacionGraficoDTO> cantidadPorTipo();

	@Query("SELECT new com.empresa.dto.HabitacionGraficoDTO(h.estadoHabitacion.descripcion, COUNT(h)) " +
	       "FROM Habitacion h GROUP BY h.estadoHabitacion.descripcion ORDER BY COUNT(h) DESC")
	List<HabitacionGraficoDTO> cantidadPorEstado();

	@Query("SELECT new com.empresa.dto.HabitacionGraficoDTO(CONCAT('Piso ', h.piso), COUNT(h)) " +
	       "FROM Habitacion h GROUP BY h.piso ORDER BY h.piso ASC")
	List<HabitacionGraficoDTO> cantidadPorPiso();
}
