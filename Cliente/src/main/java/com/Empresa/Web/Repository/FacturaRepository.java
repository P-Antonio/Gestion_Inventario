package com.Empresa.Web.Repository;

import com.Empresa.Web.Entity.FacturasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacturaRepository extends JpaRepository<FacturasEntity, Long> {
}
