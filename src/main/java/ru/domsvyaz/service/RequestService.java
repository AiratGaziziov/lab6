package ru.domsvyaz.service;

import ru.domsvyaz.dto.RequestForm;
import ru.domsvyaz.model.ResidentRequest;
import ru.domsvyaz.model.RequestStatus;
import ru.domsvyaz.repository.RequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RequestService {
    private final RequestRepository repository;

    public RequestService(RequestRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ResidentRequest register(RequestForm form) {
        ResidentRequest request = new ResidentRequest();
        request.setResidentName(form.getResidentName().trim());
        request.setAddress(form.getAddress().trim());
        request.setCategory(form.getCategory());
        request.setDescription(form.getDescription().trim());
        request.setStatus(RequestStatus.NEW);

        request = repository.save(request);
        request.setRequestNumber(String.format("DS-%06d", request.getId()));
        return repository.save(request);
    }

    public List<ResidentRequest> getAllRequests() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public ResidentRequest getById(Long id) {
        return repository.findById(id).orElseThrow();
    }
}
