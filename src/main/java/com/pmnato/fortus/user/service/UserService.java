package com.pmnato.fortus.user.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.pmnato.fortus.shared.commons._interface.IService;
import com.pmnato.fortus.shared.exception.auth_exception.PasswordDoesNotMatchException;
import com.pmnato.fortus.shared.exception.validation.ValidationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.pmnato.fortus.user.dto.UserDto;
import com.pmnato.fortus.user.entity.User;
import com.pmnato.fortus.shared.exception.not_found.UserNotFoundException;
import com.pmnato.fortus.user.repository.UserRepository;
import com.pmnato.fortus.user.service.request.UserRequest;
import com.pmnato.fortus.user.service.validator.UserValidator;
import com.pmnato.fortus.user.utils.EncryptedInputData;
import com.pmnato.fortus.user.utils.Encryptor;
import com.pmnato.fortus.user.utils.PasswordChecker;

import lombok.NonNull;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService implements IService<UserDto, UserRequest> {

    private final UserRepository repository;
    private static final Logger logger = LogManager.getLogger(UserService.class);

    public List<UserDto> findAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public UserDto findById(@NonNull Long id) {
        User user = repository.findById(id).orElseThrow(UserNotFoundException::new);
        return mapToDto(user);
    }

    public Long save(UserRequest request) {
        UserValidator validator = new UserValidator(request, repository);

        if (validator.isValidCreation()) {
            User user = Objects.requireNonNull(constructUser(request));
            user = repository.save(user);
            logger.info("{} {} registered in the system. (id={})", user.getFirstName(), user.getLastName(), user.getId());
            return user.getId();
        }

        throw new ValidationException(validator.getErrors());
    }

    public UserDto update(@NonNull Long id, UserRequest request){
        UserValidator validator = new UserValidator(request, repository);

        if (!validator.isValid()) throw new ValidationException(validator.getErrors());

        User user = repository.findById(id).orElseThrow(UserNotFoundException::new);
        Objects.requireNonNull(user);
        setData(user, request);
        repository.save(user);
        
        return mapToDto(user);        
    }

    public void delete(@NonNull Long id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new UserNotFoundException();
        }
    }

    public UserDto login(String email, String password) {
        User user = repository.findByEmail(email).orElseThrow(UserNotFoundException::new);
        boolean isPasswordCorrect = PasswordChecker.isCorrectPassword(user, password);

        if(!isPasswordCorrect) throw new PasswordDoesNotMatchException();
        
        logger.info("{} {} (id={}) logged.", user.getFirstName(), user.getLastName(), user.getId());
        return mapToDto(user);
    }

    private UserDto mapToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getMidName(),
                user.getLastName(),
                user.getEmail()
        );
    }

    private void setData(User user, UserRequest request){
        EncryptedInputData secretData = Encryptor.getEncryptData(request.password());
        user.setEmail(request.email());
        user.setFirstName(request.firstName());
        user.setMidName(request.midName());
        user.setFirstName(request.lastName());
        user.setPassword(secretData.hashedPassword());
        user.setSalt(secretData.salt());
    }

    private User constructUser(UserRequest request) {
        var encryptData = Encryptor.getEncryptData(request.password());
        return new User(
                null,
                request.firstName(),
                request.midName(),
                request.lastName(),
                request.email(),
                encryptData.hashedPassword(),
                encryptData.salt(),
                new ArrayList<>()
        );
    }
}


