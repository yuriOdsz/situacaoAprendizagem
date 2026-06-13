
package com.senai.situacaoAprendizagem.repositories;

import com.senai.situacaoAprendizagem.models.FilmeAtorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmeAtorRepository extends JpaRepository<FilmeAtorModel, Long>{

}
