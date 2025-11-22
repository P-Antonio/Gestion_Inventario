package com.Empresa.Web.Repository;

import com.Empresa.Web.Entity.EmpresaEntity;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpresaRepository extends ListCrudRepository<EmpresaEntity, Long> {

    Optional<EmpresaEntity> findByNIT (EmpresaEntity empresa);
}
