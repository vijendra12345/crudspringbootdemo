package com.crudspringbootdemo.controller;

import com.crudspringbootdemo.model.Titu;
import com.crudspringbootdemo.service.TituService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "mycontroller", description = "This is my controller")
public class TituController {

    @Autowired
    private TituService tituService;

    public TituController(TituService tituService) {
        this.tituService = tituService;
    }

    @Operation(summary = "Post method", description = "This is my post method")
    @PostMapping("/adminuser")
    public ResponseEntity<Titu> createTitu(@RequestBody Titu titu) {
        Titu savedTitu = tituService.createTitu(titu);
        return new ResponseEntity<>(savedTitu, HttpStatus.CREATED);
    }

//    @GetMapping("/allTitu")
//    public ResponseEntity<List<Titu>> getAllTitu() {
//        List<Titu> getAll = tituService.getAllTitu();
//        return new ResponseEntity<>(getAll, HttpStatus.OK);
//    }
@GetMapping("/public/allTitu/{pageNo}/{recordCount}")
public ResponseEntity<List<Titu>> getAllTitu(@PathVariable int pageNo, @PathVariable int recordCount) {
    List<Titu> getAll = tituService.getAllTitu(pageNo,recordCount);
    return new ResponseEntity<>(getAll, HttpStatus.OK);
}

@GetMapping("/user/getByName/{pageNo}/{recordCount}")
public ResponseEntity<List<Titu>> getByTituName( @PathVariable String tituName,@PathVariable int pageNo,@PathVariable int recordCount)
{
  List<Titu> byName  = tituService.getByTituName(tituName,pageNo,recordCount);
  return new ResponseEntity<>(byName,HttpStatus.OK);
}
    @GetMapping("/adminuser/{id}")
    public ResponseEntity<Titu> getOneTitu(@PathVariable int id) {
        Titu getTitu = tituService.getTituById(id);
        return new ResponseEntity<>(getTitu, HttpStatus.OK);
    }

    @PutMapping("/adminuser/{id}")
    public ResponseEntity<String> updateTitu(@RequestBody Titu titu, @PathVariable int id) {
        Titu updateTitu = tituService.updateTitu(titu, id);
        return new ResponseEntity<>("Titu updated successfully with ID: " + updateTitu.getId(), HttpStatus.OK);
    }

    @DeleteMapping("/admin/{id}")
    public String deleteTitu(@PathVariable int id) {
        tituService.deleteTitu(id);
        return "Titu with ID " + id + " has been deleted successfully";
    }
}
