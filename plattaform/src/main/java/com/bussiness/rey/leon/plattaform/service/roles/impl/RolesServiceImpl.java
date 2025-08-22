//package com.bussiness.rey.leon.plattaform.service.roles.impl;
//
//import com.bussiness.rey.leon.plattaform.model.users.Roles;
//import com.bussiness.rey.leon.plattaform.repository.roles.RolesRepository;
//import jakarta.persistence.EntityNotFoundException;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class RolesServiceImpl {
//
//    private final RolesRepository rolesRepository;
//
//    public RolesServiceImpl(RolesRepository rolesRepository) {
//        this.rolesRepository = rolesRepository;
//    }
//
//    public List<Roles> getAll() {
//        return rolesRepository.findAll();
//    }
//
//    public Roles getById(Long id) {
//        return rolesRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Roles not found with id: " + id));
//    }
//
//    public Roles create(Roles request) {
//        return rolesRepository.save(request);
//    }
//
//    public Roles update(Long id, Roles request) {
//        Roles existing = getById(id);
//        // TODO: Actualizar los campos del objeto existente con los de request
//        return rolesRepository.save(existing);
//    }
//
//    public void delete(Long id) {
//        rolesRepository.deleteById(id);
//    }
//}