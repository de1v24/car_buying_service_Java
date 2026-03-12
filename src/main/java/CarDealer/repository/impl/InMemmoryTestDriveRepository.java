package CarDealer.repository.impl;

import CarDealer.model.TestDrive.TestDriveRequest;
import CarDealer.repository.TestDriveRepository;

import java.util.*;

public class InMemmoryTestDriveRepository implements TestDriveRepository {
    private final Map<Long, TestDriveRequest> storage = new HashMap<>();

    @Override
    public TestDriveRequest save(TestDriveRequest entity) {
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<TestDriveRequest> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<TestDriveRequest> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}
