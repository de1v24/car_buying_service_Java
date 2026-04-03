package CarDealer.service.impl;

import CarDealer.exception.DomainValidationException;
import CarDealer.exception.IncompatibleComponentException;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;
import CarDealer.service.CarConfiguratorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CarConfiguratorServiceImpl implements CarConfiguratorService {

    @Override
    public CarConfiguration configureCar(CarModel model, List<Part> selectedParts) {
        boolean hasIncompatible = selectedParts.stream()
                .anyMatch(part -> !part.isCompatibleWith(model.getName()));

        if (hasIncompatible) {
            Part badPart = selectedParts.stream()
                    .filter(part -> !part.isCompatibleWith(model.getName()))
                    .findFirst().get();
            throw new IncompatibleComponentException("Нельзя поставить узел '" + badPart.getName() + "' на машину " + model.getName());
        }

        Map<String, Part> configMap = selectedParts.stream()
                .collect(Collectors.toMap(
                        Part::getCategory,
                        part -> part,
                        (existing, replacement) -> {
                            throw new DomainValidationException("Выбрано более одной детали из категории: " + existing.getCategory());
                        }
                ));

        Set<String> requiredCategories = model.getBaseConfiguration().keySet();

        Optional<String> missingCategory = requiredCategories.stream()
                .filter(category -> !configMap.containsKey(category))
                .findFirst();

        if (missingCategory.isPresent()) {
            throw new DomainValidationException("Отсутствует обязательный узел: " + missingCategory.get());
        }

        return new CarConfiguration(model, configMap);
    }
}