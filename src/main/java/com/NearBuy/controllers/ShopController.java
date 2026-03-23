package com.NearBuy.controllers;

import com.NearBuy.dto.RegisterShopDto;
import com.NearBuy.service.ShopService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/shop")
public class ShopController {

    @Autowired
    ShopService shopService;

    @PostMapping("/register")
    public void registerShop(@RequestBody RegisterShopDto registerShopDto){
        shopService.registerShop(registerShopDto);
    }
}
