package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.UserPatchDto;
import com.ecommerce.user_service.dto.UserRequestDto;
import com.ecommerce.user_service.dto.UserResponseDto;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.ResourceNotFound;
import com.ecommerce.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserResponseDto createUser(UserRequestDto requestDto) {

        // 1. Create User entity
        User user = new User();

        // 2. Copy data from DTO to entity
        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        user.setPhone(requestDto.getPhone());

        // 3. Save entity in database
        User savedUser = userRepository.save(user);

        // 4. Convert saved entity into Response DTO
        UserResponseDto responseDto = new UserResponseDto();

        responseDto.setId(savedUser.getId());
        responseDto.setName(savedUser.getName());
        responseDto.setEmail(savedUser.getEmail());
        responseDto.setPhone(savedUser.getPhone());

        // 5. Return response DTO
        return responseDto;
    }

    public List<UserResponseDto> getAllUsers(){
        List<User> all = userRepository.findAll();
        List<UserResponseDto> responseList = new ArrayList<>();
        for (User e: all){
            UserResponseDto dto = new UserResponseDto();
            dto.setId(e.getId());
            dto.setName(e.getName());
            dto.setEmail(e.getEmail());
            dto.setPhone(e.getPhone());
            responseList.add(dto);
        }
        return responseList;
    }

    public UserResponseDto getUserById(long id){
         User user =  userRepository.findById(id).orElseThrow(() -> new ResourceNotFound("user not found with id :"+id));
         UserResponseDto dto = new UserResponseDto();
         dto.setId(user.getId());
         dto.setName(user.getName());
         dto.setEmail(user.getEmail());
         dto.setPhone(user.getPhone());
         return dto;
    }

    public UserResponseDto updateUser(Long id, UserRequestDto dto){
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFound("User doesn't exist"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        User updatedUser = userRepository.save(user);

        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setName(updatedUser.getName());
        userResponseDto.setEmail(updatedUser.getEmail());
        userResponseDto.setPhone(user.getPhone());
        return userResponseDto;
    }

    public void deleteById(long id){
        userRepository.findById(id).orElseThrow(() -> new ResourceNotFound("user doesnt exist"));
        userRepository.deleteById(id);
    }

    public UserResponseDto updateExisting(Long id, UserRequestDto userRequestDto){
        User user =  userRepository.findById(id).orElseThrow(() -> new ResourceNotFound("user not found"));
        if (userRequestDto.getName() != null){
            user.setName(userRequestDto.getName());
        }
        if (userRequestDto.getEmail() != null){
            user.setEmail(userRequestDto.getEmail());
        }
        if (userRequestDto.getPhone() != null){
            user.setPhone(userRequestDto.getPhone());
        }

        User u =  userRepository.save(user);
        UserResponseDto dto = new UserResponseDto();
        dto.setId(u.getId());
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setPhone(u.getPhone());

        return dto;
    }

    public UserResponseDto updateExistingPatch(Long id, UserPatchDto userPatchDto){
        User user =  userRepository.findById(id).orElseThrow(() -> new ResourceNotFound("user not found"));
        if (userPatchDto.getName() != null){
            user.setName(userPatchDto.getName());
        }
        if (userPatchDto.getEmail() != null){
            user.setEmail(userPatchDto.getEmail());
        }
        if (userPatchDto.getPhone() != null){
            user.setPhone(userPatchDto.getPhone());
        }

        User u =  userRepository.save(user);
        UserResponseDto dto = new UserResponseDto();
        dto.setId(u.getId());
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setPhone(u.getPhone());

        return dto;
    }
}