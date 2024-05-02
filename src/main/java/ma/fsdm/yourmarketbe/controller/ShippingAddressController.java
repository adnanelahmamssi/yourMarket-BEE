package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.ShippingAddressDto;
import ma.fsdm.yourmarketbe.service.ShippingAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/shippingAddress")
@CrossOrigin(origins = "*")

public class ShippingAddressController {

    @Autowired
    ShippingAddressService shippingAddressService;

    @GetMapping(value = "/{id}")
    public ShippingAddressDto getShippingAddress(@PathVariable Long id) {
        return shippingAddressService.getShippingAddress(id);
    }

    @PostMapping
    public void updateShippingAddress(@RequestBody ShippingAddressDto shippingAddressDto) {
        shippingAddressService.updateShippingAddress(shippingAddressDto);
    }
}
