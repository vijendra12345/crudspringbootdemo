package com.crudspringbootdemo.service;



import com.crudspringbootdemo.model.Titu;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TituService {
     Titu createTitu(Titu titu);
    // List<Titu> getAllTitu();
     List<Titu> getAllTitu(int pageNo ,int recordCount);
     Titu getTituById(int id);

     List<Titu> getByTituName(String tituName, int pageNo, int recordCount);

     Titu updateTitu(Titu titu, int id);
     void deleteTitu(int id);

}
