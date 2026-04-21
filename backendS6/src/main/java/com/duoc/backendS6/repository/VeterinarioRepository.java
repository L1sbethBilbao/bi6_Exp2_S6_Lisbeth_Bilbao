package com.duoc.backendS6.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.backendS6.entity.Veterinario;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {

	List<Veterinario> findByActivoTrueOrderByNombreAsc();
}
