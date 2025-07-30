package tipone.buone.api.vehiclemanagement.common.utils;

import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import tipone.buone.api.vehiclemanagement.models.entities.Customer;

public class SpecificationBuilderUtil {

    public static <T> Specification<T> buildSearchSpec(String keyword, Set<String> searchableFields, Set<String> fetchRelations, String isActiveField) {
        return (root, query, cb) -> {
            if (fetchRelations != null && query.getResultType().equals(Customer.class)) {
                for (String relation : fetchRelations) {
                    FetchParent<?, ?> fetch = root;
                    for (String part : relation.split("\\.")) {
                        fetch = fetch.fetch(part, JoinType.LEFT);
                    }
                }
                query.distinct(true);;
            }

            List<Predicate> predicates = new ArrayList<>();
            if (isActiveField != null && !isActiveField.isBlank()) {
                predicates.add(cb.isTrue(root.get(isActiveField)));
            }
            if (keyword != null && !keyword.isBlank()) {
                List<Predicate> searchPredicates = new ArrayList<>();
                for (String field : searchableFields) {
                    Path<?> path = root;
                    for (String part : field.split("\\.")) {
                        path = path.get(part);
                    }
                    Expression<String> expression = cb.lower(path.as(String.class));
                    searchPredicates.add(cb.like(expression, keyword, '\\'));
                }
                predicates.add(cb.or(searchPredicates.toArray(new Predicate[0])));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}