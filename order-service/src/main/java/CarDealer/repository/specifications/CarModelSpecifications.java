package CarDealer.repository.specifications;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class CarModelSpecifications {

    public static Specification<CarModel> hasBrand(String brand) {
        return (root, query, criteriaBuilder) -> {
            if (brand == null || brand.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")),
                    "%" + brand.toLowerCase() + "%"
            );
        };
    }

    public static Specification<CarModel> hasPart(String partName) {
        return (root, query, criteriaBuilder) -> {
            if (partName == null || partName.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            Join<CarModel, Part> partsJoin = root.join("baseConfiguration");

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(partsJoin.get("name")),
                    partName.toLowerCase()
            );
        };
    }
}
