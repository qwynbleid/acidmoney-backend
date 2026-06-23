package org.acidsoft.acidmoneybackend.repository;

import org.acidsoft.acidmoneybackend.model.LoginEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginEventRepository extends JpaRepository<LoginEvent, Long> {
}
