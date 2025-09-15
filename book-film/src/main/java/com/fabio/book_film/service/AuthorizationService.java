package com.fabio.book_film.service;

import com.fabio.book_film.domain.user.User;
import com.fabio.book_film.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthorizationService implements UserDetailsService {

    @Autowired
    UserRepository repository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findByEmail(email);
        // Assim o springSecurity será capaz de consultar os usuários do BD
    }

    public void deleteUser(UUID id, User user) {
        var userOptional = repository.findById(id);
        if (userOptional.isPresent()) {
            User userToDelete = userOptional.get();

            if (user.getId().equals(userToDelete.getId())) {
                repository.delete(userToDelete);
            } else {
                throw new RuntimeException("Você não tem permissão para excluir este usuário.");
            }
        } else {
            throw new RuntimeException("Usuário não encontrado.");
        }
    }
}
