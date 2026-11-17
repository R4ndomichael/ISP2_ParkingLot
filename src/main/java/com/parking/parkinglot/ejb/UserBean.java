package com.parking.parkinglot.ejb;

import com.parking.parkinglot.common.CarDto;
import com.parking.parkinglot.common.UserDto;
import com.parking.parkinglot.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class UserBean {
    private static final Logger LOG = Logger.getLogger(UserBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<UserDto> copyUsersToDto(List<User> inputList){

        List<UserDto> usersDtoList_Converted = new ArrayList<>();

        for(int i = 0; i < inputList.size(); i++){

            // object parameters
            Long id = inputList.get(i).getId();
            String email = inputList.get(i).getEmail();
            String password = inputList.get(i).getPassword();
            String username = inputList.get(i).getUsername();

            UserDto userDtoObject = new UserDto(id, email, password, username);

            usersDtoList_Converted.add(userDtoObject);

        }

        return usersDtoList_Converted;
    }

    public List<UserDto> findAllUsers(){

        try {
            LOG.info("findAllUsers");

            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT c FROM User c", User.class);
            List<User> users = typedQuery.getResultList();

            return copyUsersToDto(users);
        }
        catch (Exception e){
            throw new EJBException(e);
        }

    }
}
