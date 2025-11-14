package com.ssau.userservice.service;

import com.ssau.userservice.dto.UserDto;
import com.ssau.userservice.entity.User;
import com.ssau.userservice.repository.UserRepository;
import com.ssau.userservice.service.feign.CompanyServiceFeignClient;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repository;
    private final CompanyServiceFeignClient feignClient;

    // Конструктор без Lombok
    public UserService(UserRepository repository, CompanyServiceFeignClient feignClient) {
        this.repository = repository;
        this.feignClient = feignClient;
    }

    @Transactional
    public Long createUser(UserDto dto) {
        Boolean existById = feignClient.existById(dto.getCompanyId());
        if (!existById) {
            throw new EntityNotFoundException(
                String.format("Компании с идентификатором %s не существует", dto.getCompanyId())
            );
        }
        return repository.save(UserDto.toEntity(dto)).getId();
    }

    public Boolean existsById(Long userId) {
        Optional<User> userOpt = repository.findById(userId);
        if (userOpt.isPresent()) {
            return userOpt.get().getEnabled();
        }
        return false;
    }

    public String getUserNameById(Long userId) {
        Optional<User> userOpt = repository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new EntityNotFoundException(
                String.format("Пользователя с идентификатором %s не существует", userId)
            );
        }
        return userOpt.get().getName();
    }

    public Long setUserState(Long userId, boolean isEnabled) {
        Optional<User> optionalUser = repository.findById(userId);
        if (optionalUser.isEmpty()) {
            throw new EntityNotFoundException(
                String.format("Пользователя с идентификатором %s не существует", userId)
            );
        }
        User user = optionalUser.get();
        user.setEnabled(isEnabled);
        return repository.save(user).getId();
    }

    public List<UserDto> getAllUsers() {
        List<User> users = repository.findAll();
        List<UserDto> userDtos = new ArrayList<>(users.size());
        for (User user : users) {
            UserDto dto = UserDto.toDto(user);
            dto.setCompanyName(feignClient.getCompanyNameById(dto.getCompanyId()));
            userDtos.add(dto);
        }
        return userDtos;
    }

    public Long updateUser(UserDto dto) {
        User user = repository.findById(dto.getId()).orElseThrow(
            () -> new EntityNotFoundException(
                String.format("Пользователя с идентификатором %s не существует", dto.getId())
            )
        );
        if (dto.getName() != null) {
            user.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        if(dto.getLogin() != null) {
        	user.setLogin(dto.getLogin());
        }
        if(dto.getPassword() != null) {
        	user.setPassword(dto.getPassword());
        }
        if(dto.getEnabled() != null) {
        	user.setEnabled(dto.getEnabled());
        }
        if (dto.getCompanyId() != null && !dto.getCompanyId().equals(user.getCompanyId())) {
            Boolean existById = feignClient.existById(dto.getCompanyId());
            if (!existById) {
                throw new EntityNotFoundException(
                    String.format("Компании с идентификатором %s не существует", dto.getCompanyId())
                );
            }
            user.setCompanyId(dto.getCompanyId());
        }
        return repository.save(user).getId();
    }
}