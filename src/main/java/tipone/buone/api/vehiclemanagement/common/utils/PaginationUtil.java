package tipone.buone.api.vehiclemanagement.common.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import tipone.buone.api.vehiclemanagement.common.constants.Constant;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.pagination.PaginationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.pagination.SortDTO;
import java.util.ArrayList;
import java.util.List;

public class PaginationUtil {
    public static Pageable toPageable(List<SortDTO> sortModels, PaginationDTO pagination) {
        List<Sort.Order> orders = new ArrayList<>();
        if (sortModels != null) {
            for (SortDTO sort : sortModels) {
                if (!Constant.CUSTOMER_SORT_FIELDS.contains(sort.getField())) {
                    throw new AppException(ErrorCode.VALIDATION_ERROR, "Invalid sort field: " + sort.getField());
                }
                Sort.Direction dir = Sort.Direction.fromString(sort.getSort().name());
                orders.add(new Sort.Order(dir, sort.getField()));
            }
        }
        return PageRequest.of(pagination.getPage(), pagination.getPageSize(), Sort.by(orders));
    }
}