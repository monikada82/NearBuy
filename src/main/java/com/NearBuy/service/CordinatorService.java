package com.NearBuy.service;

import com.NearBuy.dto.InviteCordinatorDto;
import com.NearBuy.enums.UserType;
import com.NearBuy.exceptions.NotAuthorizedException;
import com.NearBuy.models.User;
import com.NearBuy.utilities.MappingUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CordinatorService {

    UserService userService;
    MappingUtility mappingUtility;

    @Autowired
    public CordinatorService(UserService userService,
                             MappingUtility mappingUtility){
        this.userService = userService;
        this.mappingUtility = mappingUtility;
    }

    public void inviteCordinator(int userId,
                                 InviteCordinatorDto inviteCordinatorDto){

        User user = userService.getUserById(userId);
        if(user == null || !(user.getUserType().equals(UserType.ADMIN.toString()) || user.getUserType().equals(UserType.MAINT.toString()))){
            throw new NotAuthorizedException("User is not allowed to perform this action");
        }

        User cordinator = mappingUtility.mapInviteAdminDtoToUserObject(inviteCordinatorDto);
        cordinator.setUserType(UserType.SERVICE_DESK_EXECUTIVE.toString());

        cordinator = userService.saveOrUpdateUser(cordinator);

    }

}
