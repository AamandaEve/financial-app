package com.ms.finances.services;

import com.ms.finances.models.dtos.UserResponseDTO;
import com.ms.finances.models.dtos.UserSaveDTO;
import com.ms.finances.models.entities.Users;
import org.hibernate.query.Page;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponseDTO save(UserSaveDTO userSaveDTO);
    UserResponseDTO edit(UUID userId, UserSaveDTO newUser);
    Users findById(UUID userId);
    List<Users> findAllByIds(Iterable<UUID> userIds);
    Page findAll(Pageable pageable);
}
