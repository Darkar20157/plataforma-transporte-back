package com.bussiness.rey.leon.plattaform.service.users.imp;
import com.bussiness.rey.leon.plattaform.dto.thirdparty.ClientRequest;
import com.bussiness.rey.leon.plattaform.dto.users.UserRequest;
import com.bussiness.rey.leon.plattaform.mapper.user.UserMapper;
import com.bussiness.rey.leon.plattaform.model.thirdparty.Client;
import com.bussiness.rey.leon.plattaform.model.thirdparty.ThirdParty;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.repository.users.UsersRepository;
import com.bussiness.rey.leon.plattaform.service.thirdparty.ThirdPartyService;
import com.bussiness.rey.leon.plattaform.service.users.UserService;
import com.bussiness.rey.leon.plattaform.specification.user.UserSpecification;
import com.bussiness.rey.leon.plattaform.utils.Password;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UsersRepository usersRepository;
    private final ThirdPartyService thirdPartyService;
    private final UserMapper userMapper;

    public UserServiceImpl(UsersRepository usersRepository, ThirdPartyService thirdPartyService, UserMapper userMapper) {
        this.usersRepository = usersRepository;
        this.thirdPartyService = thirdPartyService;
        this.userMapper = userMapper;
    }

    public Page getAll(Pageable pageable, String searchText) {

        try {
            if(Strings.isBlank(searchText) || Strings.isEmpty(searchText)) {
                return this.usersRepository.findAll(pageable);
            }else{
                Specification<User> userSpecification = UserSpecification.containsTextInAttributes(searchText);
                return this.usersRepository.findAll(userSpecification, pageable);
            }
        }catch (Exception ex) {
            throw new RuntimeException("Error al mostrar la data de los usuarios: "+ex.getMessage(), ex);
        }
    }

    public User getById(Long id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    public User getFindByUsername(String username) {
        return this.usersRepository.findUserByUsername(username);
    }

    public User create(UserRequest request) {
        ThirdParty existing = null;
        try {
            if (Strings.isBlank(request.getPasswordHash())) {
                throw new RuntimeException("La contraseña es obligatoria");
            }
            //TODO: Valida que el thirdParty existe lo setea sino lo agrega como nuevo
            if(request.getThirdPartyUser().getId() == 0) {
                existing = this.thirdPartyService.getByDocumentNro(request.getThirdPartyUser().getTypeDocument(), request.getThirdPartyUser().getDocumentNro());
                if (existing != null) {
                    throw new IllegalArgumentException("documentNro existing");
                }
                existing = this.thirdPartyService.getByEmail(request.getThirdPartyUser().getEmail());
                if (existing != null) {
                    throw new IllegalArgumentException("email exist");
                }
            }else {
                existing = this.thirdPartyService.getById(request.getThirdPartyUser().getId());
            }
            //TODO: Logica de Password
            if (Strings.isNotBlank(request.getPasswordHash())) {
                String hashedPassword = Password.hashPassword(request.getPasswordHash());
                request.setPasswordHash(hashedPassword);
            }

            User user = this.userMapper.toEntity(request);
            if (existing != null && request.getThirdPartyUser().getId() != 0) {
                user.setThirdPartyUser(existing);
            }else {
                user.getThirdPartyUser().setId(null);
            }
            return this.usersRepository.save(user);
        }catch (Exception e) {
            throw new RuntimeException("Error creating user error: "+e.getMessage() , e);
        }
    }

    public User update(Long id, UserRequest request) {
        // TODO: Actualizar los campos del objeto existente con los de request
        try {
            User existing = this.getById(id);
            if (existing == null) {
                throw new IllegalArgumentException("User not found");
            }

            this.userMapper.update(existing, request);

            //TODO: Logica para el manejo de password
            if (Strings.isNotBlank(request.getPasswordHash())) {
                String hashedPassword = Password.hashPassword(request.getPasswordHash());
                existing.setPasswordHash(hashedPassword);
            }

            return this.usersRepository.save(existing);
        }catch (EntityNotFoundException e){
            throw new RuntimeException("User not found with id: "+id);
        }catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid user data: "+e.getMessage());
        }catch (Exception e) {
            throw new RuntimeException("Error updating user error: "+e.getMessage(), e);
        }
    }

    public void delete(Long id) {
        try {
            User user = this.getById(id);
            if (user == null) {
                throw new IllegalArgumentException("User not found");
            }
            if (user.getThirdPartyUser() != null) {
                ThirdParty thirdParty = this.thirdPartyService.getById(user.getThirdPartyUser().getId());
                if (thirdParty != null) {
                    //Rompe la relacion desde thirdParty
                    thirdParty.setAdministrative(null);
                    this.thirdPartyService.update(thirdParty.getId(), thirdParty);

                    user.setThirdPartyUser(null);
                    UserRequest userRequest = this.userMapper.toRequest(user);
                    this.update(id, userRequest);
                }
            }
            this.usersRepository.delete(user);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting client error: "+e.getMessage(), e);
        }
    }
}