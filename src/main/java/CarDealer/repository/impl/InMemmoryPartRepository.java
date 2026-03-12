package CarDealer.repository.impl;

import CarDealer.model.car.Part;
import CarDealer.repository.PartRepository;

import java.util.*;

public class InMemmoryPartRepository implements PartRepository {
    private final Map<Long, Part> storage = new HashMap<>();

    @Override
    public Part save(Part part) {
        storage.put(part.getId(), part);
        return part;
    }

    @Override
    public Optional<Part> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Part> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

}
