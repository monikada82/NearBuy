package com.NearBuy.service;

import com.NearBuy.dto.RegisterShopDto;
import com.NearBuy.models.RegistrationRequest;
import com.NearBuy.models.Shop;
import com.NearBuy.models.User;
import com.NearBuy.repositories.ShopRepository;
import com.NearBuy.utilities.MappingUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShopService {

    @Autowired
    MappingUtility mappingUtility;
    @Autowired
    UserService userService;
    @Autowired
    ShopRepository shopRepository;
    @Autowired
    RegistrationRequestService registrationRequestService;

    public Shop saveOrUpdateShop(Shop shop){
        return shopRepository.save(shop);
    }

    public void registerShop(RegisterShopDto registerShopDto){
        // We need to map RegisterShopDto to shop model and user Model
        // User Model
        User shopKeeper = mappingUtility.mapRegisterShopDtoToShopkeeper(registerShopDto);
        shopKeeper = userService.saveOrUpdateUser(shopKeeper);
        Shop shop = mappingUtility.mapRegisterShopDtoToShopModel(registerShopDto, shopKeeper);
        shop = this.saveOrUpdateShop(shop);
        RegistrationRequest registrationRequest = new RegistrationRequest();
        registrationRequest.setShop(shop);
        registrationRequest.setShopDescription("New Shop Registration Request");
        registrationRequestService.saveOrUpdate(registrationRequest);
    }

}
