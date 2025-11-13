package com.dssid.dev.tracker_device_api.api.assemblies;

import com.dssid.dev.tracker_device_api.api.records.requests.UserRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.AutenticadoResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.UserResponse;
import com.dssid.dev.tracker_device_api.domain.entities.User;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class UserAssembler {

    @Autowired
    private ModelMapper mapper;

    public User convertToEntity(UserRequest user) {
        return mapper.map(user, User.class);
    }

    public UserResponse convertToUserResponse(User user) {
        return mapper.map(user, UserResponse.class);
    }

    public AutenticadoResponse convertToAutenticadoResponse(User user) {
        mapper.addMappings(new PropertyMap<User, AutenticadoResponse>() {
            @Override
            protected void configure() {
                map().setToken(source.getIdUser());
            }
        });
        return mapper.map(user, AutenticadoResponse.class);
    }

}
