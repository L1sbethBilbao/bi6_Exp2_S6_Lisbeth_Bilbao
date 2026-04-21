package com.duoc.backendS6.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.backendS6.entity.Cita;

public interface CitaRepository extends JpaRepository<Cita, Long> {

	List<Cita> findAllByOrderByFechaHoraDesc();

	List<Cita> findByVeterinario_IdOrderByFechaHoraDesc(Long veterinarioId);
}
