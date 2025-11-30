package com.portal.lms.Repository;

import com.portal.lms.Model.Modules;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<Modules,Long> {
}
