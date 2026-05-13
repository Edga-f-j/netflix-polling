package com.proyect_netflix.sevice;

import com.proyect_netflix.DTO.UserDTO;
import com.proyect_netflix.DTO.UserRequestDTO;
import com.proyect_netflix.entity.User;
import com.proyect_netflix.mapper.Mapper;
import com.proyect_netflix.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final Mapper mapper;

    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found with id " + id));

        return mapper.toDTO(user);
    }

    @Override
    public UserDTO save(UserRequestDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already registered: " + dto.getEmail());
        }

        User user = mapper.toEntity(dto);
        return mapper.toDTO(userRepository.save(user));
    }
}
