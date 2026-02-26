package com.tnsif.shoppingMall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class adminController {

    @Autowired
    private adminService service;

    // CREATE
    @PostMapping("/add")
    public String add(@RequestBody adminEntity admin) {
        service.save(admin);
        return "Admin added successfully!";
    }

    // READ ALL
    @GetMapping("/all")
    public List<adminEntity> list() { return service.listAll(); }

    // READ ONE
    @GetMapping("/{id}")
    public adminEntity getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE (APPROVE)
    @PutMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        return service.approveAdmin(id);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Admin deleted successfully!";
    }
}