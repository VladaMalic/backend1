
package com.example.school.service;

import com.example.school.dto.CreateUserRequest;
import com.example.school.model.User;
import com.example.school.model.UserCredentials;
import com.example.school.model.UserPersonalData;
import com.example.school.repository.UserCredentialsRepository;
import com.example.school.repository.UserPersonalDataRepository;
import com.example.school.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserCredentialsRepository userCredentialsRepository;
    private final UserPersonalDataRepository userPersonalDataRepository;

    public UserService(
            UserRepository userRepository,
            UserCredentialsRepository userCredentialsRepository,
            UserPersonalDataRepository userPersonalDataRepository
    ) {
        this.userRepository = userRepository;
        this.userCredentialsRepository = userCredentialsRepository;
        this.userPersonalDataRepository = userPersonalDataRepository;
    }

    // Metoda de creare a utilizatorului
    @Transactional
    public void createUser(CreateUserRequest request) {

        // 1. Cream utilizatorul
        User user = new User();
        userRepository.save(user);

        // 2. Cream credentialele
        UserCredentials credentials = new UserCredentials();
        credentials.setUser(user);
        credentials.setUsername(request.getUsername());
        credentials.setPasswordHash(request.getPassword());

        userCredentialsRepository.save(credentials);

        // 3. Cream datele personale
        UserPersonalData personalData = new UserPersonalData();
        personalData.setUser(user);
        personalData.setFirstName(request.getFirstName());
        personalData.setLastName(request.getLastName());
        personalData.setBirthDate(request.getBirthDate());

        userPersonalDataRepository.save(personalData);
    }
}
