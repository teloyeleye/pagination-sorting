package com.teloyeleye.pagination_sorting.repository;

import com.teloyeleye.pagination_sorting.model.UserModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.SearchResult;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel,Long>, JpaSpecificationExecutor<UserModel> {
    Page<UserModel> findByName(String name, Pageable pageable);

}
