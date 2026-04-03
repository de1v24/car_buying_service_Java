package CarDealer.controller;


import CarDealer.dto.CarModelDTO;
import CarDealer.mapper.CarModelMapper;
import CarDealer.model.car.CarModel;
import CarDealer.repository.CarModelRepository;
import CarDealer.repository.specifications.CarModelSpecifications;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/car-models")
@RequiredArgsConstructor
@Tag(name = "Car Models", description = "Управление моделями автомобиля и фильтрация")
public class CarModelController {
    private final CarModelRepository carModelRepository;
    private final CarModelMapper carModelMapper;

    @GetMapping
    @Operation(summary = "Получить список моделей с фильтрацией по марке и деталям")
    public List<CarModelDTO> getCarModels(@RequestParam(required = false) String brand,
                                          @RequestParam(required = false) String partName) {
        Specification<CarModel> spec = Specification.where(CarModelSpecifications.hasBrand(brand)).and(CarModelSpecifications.hasPart(partName));
        List<CarModel> models = carModelRepository.findAll(spec);
        return carModelMapper.toDTOList(models);
    }
}
