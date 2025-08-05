package com.crudspringbootdemo.service;

import com.crudspringbootdemo.exception.AlreadyExistsException;
import com.crudspringbootdemo.exception.TituNotFoundException;
import com.crudspringbootdemo.model.Titu;
import com.crudspringbootdemo.repository.TituRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TituServiceImpl implements TituService {

    @Autowired
    private TituRepository tituRepository;


    public TituServiceImpl(TituRepository tituRepository) {
        this.tituRepository = tituRepository;
    }


    @Override
    public Titu createTitu(Titu titu) {
        boolean mobileExists = tituRepository.existsByMobileNo(titu.getMobileNo());
        boolean emailExists = tituRepository.existsByEmailId(titu.getEmailId());

        if (mobileExists || emailExists) {
            String message = "Duplicate entry: ";
            if (mobileExists) message += "MobileNo " + titu.getMobileNo() + " ";
            if (emailExists) message += "EmailId " + titu.getEmailId();
            throw new AlreadyExistsException(message.trim());
        }

        return tituRepository.save(titu);
    }


    //    @Override
//    public List<Titu> getAllTitu()
//    {
//     return tituRepository.findAll();
//    }
    @Override
    public List<Titu> getAllTitu(int pageNo, int recordCount) {
        Pageable pageable = PageRequest.of(pageNo, recordCount, Sort.by("tituName"));
        return tituRepository.findAll(pageable).get().toList();
    }

    @Override
    public Titu getTituById(int id) {
        return tituRepository.findById(id).orElseThrow(() ->
                new TituNotFoundException("Titu not found with this id" + id));
    }

    @Override
    public List<Titu> getByTituName(String tituName, int pageNo, int recordCount) {
        Pageable pageable = PageRequest.of(pageNo, recordCount, Sort.by("empAge"));
        return tituRepository.getByTituName(tituName, pageable);
    }

    @Override
    public Titu updateTitu(Titu titu, int id) {
        Titu existing = tituRepository
                .findById(id)
                .orElseThrow(() ->
                        new TituNotFoundException
                                ("Titu not found with this id--" + id + "please create first then update the record"));

        existing.setName(titu.getName());
        existing.setAddress(titu.getAddress());
        existing.setAge(titu.getAge());
        existing.setSalary(titu.getSalary());
        existing.setMobileNo(titu.getMobileNo());


        return tituRepository.save(existing);
    }

    @Override
    public void deleteTitu(int id) {
        Titu existing = tituRepository.findById(id)
                .orElseThrow(() ->
                        new TituNotFoundException
                                ("Titu not found with this id--" + id + " please create first then delete the record"));

        tituRepository.delete(existing);

    }


}
