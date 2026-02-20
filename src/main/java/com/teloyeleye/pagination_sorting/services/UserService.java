package com.teloyeleye.pagination_sorting.services;

import com.teloyeleye.pagination_sorting.model.UserModel;
import com.teloyeleye.pagination_sorting.repository.UserRepository;
import com.teloyeleye.pagination_sorting.specification.UserSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


//    public List<UserModel> fetchAllUsers(Pageable pageable,String search) {
//        if (search == null){
//            return userRepository.findAll(pageable).getContent();
//        } else {
//            return userRepository.findByName(search,pageable).getContent();
//        }
//
//    }

    public List<UserModel> fetchAllUsers(Pageable pageable, Long id, String name, String dept, Date startDate,Date endDate) {
        Specification<UserModel> specification = UserSpecification.getSpecification(id, name, dept, startDate, endDate);
        return userRepository.findAll(specification,pageable).getContent();

    }


}
