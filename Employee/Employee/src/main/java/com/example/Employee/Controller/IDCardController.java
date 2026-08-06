package com.example.Employee.Controller;

import com.example.Employee.Entity.IDCard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/idcard")
public class IDCardController {

    @Autowired
    private IDCardService idCardService;

    // Create ID Card
    @PostMapping
    public IDCard createIDCard(@RequestBody IDCard idCard) {
        return idCardService.saveIDCard(idCard);
    }

    // Get All ID Cards
    @GetMapping
    public List<IDCard> getAllIDCards() {
        return idCardService.getAllIDCards();
    }

    // Get ID Card by ID
    @GetMapping("/{id}")
    public IDCard getIDCardById(@PathVariable Long id) {
        return idCardService.getIDCardById(id);
    }

    // Update ID Card
    @PutMapping("/{id}")
    public IDCard updateIDCard(@PathVariable Long id,
                               @RequestBody IDCard idCard) {
        return idCardService.updateIDCard(id, idCard);
    }

    // Delete ID Card
    @DeleteMapping("/{id}")
    public String deleteIDCard(@PathVariable Long id) {
        idCardService.deleteIDCard(id);
        return "ID Card deleted successfully";
    }
}