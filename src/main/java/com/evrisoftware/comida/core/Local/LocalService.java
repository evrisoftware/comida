package com.evrisoftware.comida.core.Local;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocalService {

    private final LocalRepository localRepository;

    public List<Local> findAll() {
        return localRepository.findAll();
    }

    public Local findById(Long id) {
        return localRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Local not found"));
    }

    public Local save(Local local) {
        return localRepository.save(local);
    }

    public Local update(Long id, Local localDetails) {
        Local local = findById(id);
        local.setName(localDetails.getName());
        local.setAddress(localDetails.getAddress());
        local.setPhone(localDetails.getPhone());
        return localRepository.save(local);
    }

    public void delete(Long id) {
        localRepository.deleteById(id);
    }
}
