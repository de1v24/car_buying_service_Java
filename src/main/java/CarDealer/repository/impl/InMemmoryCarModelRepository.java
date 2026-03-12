package CarDealer.repository.impl;

import CarDealer.model.car.CarModel;
import CarDealer.repository.CarModelRepository;

import java.util.*;


public class InMemmoryCarModelRepository implements CarModelRepository {
    private final Map<String, CarModel> storage = new HashMap<>();

    @Override
    public CarModel save(CarModel model) {
        storage.put(model.getName(), model);
        return model;
    }

    @Override
    public Optional<CarModel> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<CarModel> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(String id) {
        storage.remove(id);
    }
}
