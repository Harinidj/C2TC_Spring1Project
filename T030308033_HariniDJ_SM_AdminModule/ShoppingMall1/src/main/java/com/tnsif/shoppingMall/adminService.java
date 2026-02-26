package com.tnsif.shoppingMall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class adminService {

    @Autowired
    private adminRepository repo;

    public List<adminEntity> listAll() { return repo.findAll(); }

    public void save(adminEntity admin) { repo.save(admin); }

    public adminEntity getById(Long id) { 
        return repo.findById(id).orElse(null); 
    }

    public void delete(Long id) { repo.deleteById(id); }

    // This now UPDATES the database row
    public String approveAdmin(Long id) {
        adminEntity admin = getById(id);
        if (admin != null) {
            admin.setActive(true); // Flip the switch
            repo.save(admin);      // Save the change
            return "Admin ID " + id + " has been ACTIVATED in database.";
        }
        return "Admin not found.";
    }
}