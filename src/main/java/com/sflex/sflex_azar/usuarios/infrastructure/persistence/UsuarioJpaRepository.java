package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Long> {


    /**
     * Obtiene la edad máxima de los usuarios.
     *
     * @return Edad máxima o null si no hay usuarios.
     */
    @Query("SELECT MAX(u.edad) FROM UsuarioJpaEntity u")
    Integer findMaxEdad();

}
