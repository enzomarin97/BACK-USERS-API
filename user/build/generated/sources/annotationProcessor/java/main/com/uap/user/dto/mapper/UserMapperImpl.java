package com.uap.user.dto.mapper;

import com.uap.user.dto.entity.User;
import com.uap.user.dto.model.UserResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-06T22:28:58+0000",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.4.1.jar, environment: Java 21.0.11 (Ubuntu)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserResponse toDTO(User usuario) {
        if ( usuario == null ) {
            return null;
        }

        UserResponse.UserResponseBuilder userResponse = UserResponse.builder();

        if ( usuario.getExternalId() != null ) {
            userResponse.id( usuario.getExternalId().toString() );
        }
        userResponse.created( usuario.getCreatedDate() );
        userResponse.lastUpdated( usuario.getUpdateDate() );
        userResponse.fullName( usuario.getFullName() );
        userResponse.email( usuario.getEmail() );

        return userResponse.build();
    }
}
