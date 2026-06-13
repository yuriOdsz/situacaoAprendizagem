package com.senai.situacaoAprendizagem.repositories;
import com.senai.situacaoAprendizagem.models.FilmeModel;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmeRepository extends JpaRepository<FilmeModel, Long>{
    
    Optional<FilmeModel> findByNome(String nome);
    
}
