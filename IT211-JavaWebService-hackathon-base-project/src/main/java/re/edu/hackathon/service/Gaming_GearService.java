package re.edu.hackathon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import re.edu.hackathon.common.Type;
import re.edu.hackathon.dto.request.CreateGaming_GearDTO;
import re.edu.hackathon.dto.request.UpdateGaming_GearDTO;
import re.edu.hackathon.entity.GamingGear;
import re.edu.hackathon.exception.NotFoundException;
import re.edu.hackathon.repository.Gaming_GearRepository;

@Service
public class Gaming_GearService {
    @Autowired
    private Gaming_GearRepository gaming_GearRepository;
    public ResponseEntity<?> getByID(Long id) {
        GamingGear gamingGear = gaming_GearRepository.findById(id).orElse(null);
        if(gamingGear == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("sản phẩm không tồn tại");
        }
        return ResponseEntity.ok(gamingGear);

    }
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(gaming_GearRepository.findAll(), HttpStatus.OK);
    }
    public GamingGear findById(Long id) {
        return gaming_GearRepository.findById(id).orElseThrow(() -> new NotFoundException("sản phẩm không tồn tại"));
    }
    public ResponseEntity<?> addGaming(CreateGaming_GearDTO createProductDTO) {
        GamingGear gamingGear = GamingGear.builder()
                .product_name(createProductDTO.getProduct_name())
                .serial_code(createProductDTO.getSerial_code())
                .price(createProductDTO.getPrice())
                .type(Type.KEYBOARD)
                .build();
        return new ResponseEntity<>(gaming_GearRepository.save(gamingGear), HttpStatus.CREATED);
    }

    public ResponseEntity<?> updateGaming(UpdateGaming_GearDTO updateProductDTO, Long id){
        GamingGear product = findById(id);
        product.setProduct_name(updateProductDTO.getProduct_name());
        product.setSerial_code(updateProductDTO.getSerial_code());
        product.setPrice(updateProductDTO.getPrice());
        return new ResponseEntity<>(gaming_GearRepository.save(product), HttpStatus.OK);
    }
    public ResponseEntity<?> updateProductById(Long id, UpdateGaming_GearDTO updateProductDTO){
        GamingGear product = findById(id);
        if(updateProductDTO.getProduct_name() != null){
            updateProductDTO.setProduct_name(updateProductDTO.getProduct_name());
        }
        if(updateProductDTO.getSerial_code() != null){
            updateProductDTO.setSerial_code(updateProductDTO.getSerial_code());
        }
        if(updateProductDTO.getPrice() != null){
            updateProductDTO.setPrice(updateProductDTO.getPrice());
        }
        if(updateProductDTO.getType() != null){
            updateProductDTO.setType(updateProductDTO.getType());
        }
        return new ResponseEntity<>(gaming_GearRepository.save(product), HttpStatus.OK);
    }
    public ResponseEntity<?> deleteGaming(Long id) {
        GamingGear product = findById(id);
        gaming_GearRepository.delete(product);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    public ResponseEntity<?> deleteAllGaming() {
        gaming_GearRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
