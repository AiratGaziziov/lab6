package ru.domsvyaz.repository;

import ru.domsvyaz.model.ResidentRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RequestRepository extends JpaRepository<ResidentRequest, Long> {
    List<ResidentRequest> findAllByOrderByCreatedAtDesc();
}
