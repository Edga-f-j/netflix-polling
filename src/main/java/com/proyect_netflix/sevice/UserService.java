package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.UserDTO;
import com.proyect_netflix.DTO.UserRequestDTO;

import java.util.List;

public interface UserService {

    List<UserDTO> getAll();
    UserDTO getById(Long id);
    UserDTO save(UserRequestDTO dto);
}
