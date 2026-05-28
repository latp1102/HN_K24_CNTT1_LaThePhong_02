package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.hackathon.dto.request.CreateGaming_GearDTO;
import re.edu.hackathon.dto.request.UpdateGaming_GearDTO;
import re.edu.hackathon.service.Gaming_GearService;

@RestController
@RequestMapping("/api/products")
public class Gaming_GearController {
    @Autowired
    private Gaming_GearService gamingGearService;
    @GetMapping("/{id}")
    public ResponseEntity<?> getByID(@Valid @PathVariable Long id) {
        return gamingGearService.getByID(id);
    }
    @GetMapping
    public ResponseEntity<?> getAll() {
        return gamingGearService.getAll();
    }
    @PostMapping
    public ResponseEntity<?> addGaming(@Valid @RequestBody CreateGaming_GearDTO createProductDTO) {

        return gamingGearService.addGaming(createProductDTO);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateGaming(@Valid @RequestBody UpdateGaming_GearDTO updateProductDTO, @PathVariable Long id) {
        return gamingGearService.updateGaming(updateProductDTO, id);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateGamingById(@Valid @RequestBody UpdateGaming_GearDTO updateProductDTO, @PathVariable Long id) {
        return gamingGearService.updateProductById(id, updateProductDTO);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGaming(@PathVariable Long id) {
        return gamingGearService.deleteGaming(id);
    }
    @DeleteMapping
    public ResponseEntity<?> deleteAllGaming() {
        return gamingGearService.deleteAllGaming();
    }
}
