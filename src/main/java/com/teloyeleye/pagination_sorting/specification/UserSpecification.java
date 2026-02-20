package com.teloyeleye.pagination_sorting.specification;

import com.teloyeleye.pagination_sorting.model.UserModel;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UserSpecification {
    public static Specification<UserModel> getSpecification(Long id, String name, String dept, Date startDate, Date endDate){
        return new Specification<UserModel>() {
            @Override
            public @Nullable Predicate toPredicate(Root<UserModel> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                List<Predicate> list = new ArrayList<>();

                if (name != null && !name.isEmpty()){
                    list.add(criteriaBuilder.like(root.get("name"),"%" + name + "%"));
                }

                if (id != null ){
                    list.add(criteriaBuilder.equal(root.get("id"),id));
                }

                if (dept != null && !dept.isEmpty()){
                    list.add(criteriaBuilder.like(root.get("dept"),"%"+ dept +"%"));
                }

                if (startDate != null && endDate != null){
                    list.add(criteriaBuilder.and(
                            criteriaBuilder.lessThanOrEqualTo(root.get("joinDate"),endDate),
                            criteriaBuilder.greaterThanOrEqualTo(root.get("joinDate"),startDate)
                    ));
                }

                return criteriaBuilder.or(list.toArray( new Predicate[0]));
            }
        };
    }
}
