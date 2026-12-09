package com.parking.parkinglot.ejb;

import com.parking.parkinglot.common.CarDto;
import com.parking.parkinglot.common.UserDto;
import com.parking.parkinglot.entities.User;
import com.parking.parkinglot.entities.UserGroup;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

@Stateless
public class UserBean {
    private static final Logger LOG = Logger.getLogger(UserBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    PasswordBean passwordBean;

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

    public void createUser(String username, String email, String password, Collection<String> groups) {
        LOG.info("createUser");

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordBean.convertToSha256(password));
        entityManager.persist(newUser);
        assignGroupsToUser(username, groups);
    }

    public UserDto findById(Long userId) {
        LOG.info("findById");

        User user = entityManager.find(User.class, userId);
        if (user == null) {
            return null;
        }

        return new UserDto(user.getId(), user.getEmail(), user.getPassword(), user.getUsername());
    }

    public List<String> findUserGroupsByUsername(String username) {
        LOG.info("findUserGroupsByUsername");

        return entityManager
                .createQuery("SELECT g.userGroup FROM UserGroup g WHERE g.username = :username", String.class)
                .setParameter("username", username)
                .getResultList();
    }

    public void updateUser(Long userId, String username, String email, String password, Collection<String> groups) {
        LOG.info("updateUser");

        User user = entityManager.find(User.class, userId);
        String oldUsername = user.getUsername();

        user.setUsername(username);
        user.setEmail(email);

        // the password is changed only if a new one was entered
        if (password != null && !password.isEmpty()) {
            user.setPassword(passwordBean.convertToSha256(password));
        }

        // usergroups are linked by username, so they are replaced
        entityManager.createQuery("DELETE FROM UserGroup g WHERE g.username = :username")
                .setParameter("username", oldUsername)
                .executeUpdate();
        assignGroupsToUser(username, groups);
    }

    private void assignGroupsToUser(String username, Collection<String> groups) {
        LOG.info("assignGroupsToUser");

        for (String group : groups) {
            UserGroup userGroup = new UserGroup();
            userGroup.setUsername(username);
            userGroup.setUserGroup(group);
            entityManager.persist(userGroup);
        }
    }

    public Collection<String> findUsernamesByUserIDs(Set<Long> userIds) {

        List<String> usernames =
                entityManager.createQuery("SELECT u.username FROM User u WHERE u.id IN :userIds", String.class)
                        .setParameter("userIds", userIds)
                        .getResultList();

        return usernames;

    }
}
