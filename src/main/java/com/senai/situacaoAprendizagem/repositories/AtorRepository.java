package com.senai.situacaoAprendizagem.repositories;

import com.senai.situacaoAprendizagem.models.AtorModel;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtorRepository extends JpaRepository<AtorModel, Long> {

    Optional<AtorModel> findByNome(String nome);
}
