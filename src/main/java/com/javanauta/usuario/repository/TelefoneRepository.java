package com.kadolas.aprendendospring.infraestructure.repository;

import com.kadolas.aprendendospring.infraestructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
}
