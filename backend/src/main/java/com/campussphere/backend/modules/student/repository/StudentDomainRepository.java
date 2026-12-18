
package com.campussphere.backend.modules.student.repository;

import com.campussphere.backend.modules.student.entity.StudentDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentDomainRepository
        extends JpaRepository<StudentDomain, Long> {

    boolean existsByDomainNameIgnoreCase(String domainName);

    boolean existsByDomainNameIgnoreCaseAndDomainIdNot(
            String domainName,
            Long domainId
    );
}
