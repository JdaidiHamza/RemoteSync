package com.remotesync.application.user.service;

import com.remotesync.application.globalDTO.GlobalDTO;
import com.remotesync.application.user.record.request.*;
import com.remotesync.application.user.record.response.*;
import com.remotesync.application.user.record.request.*;
import com.remotesync.application.user.record.response.AssociateProfileDTO;
import com.remotesync.application.user.record.response.LoginResponseDTO;
import com.remotesync.application.user.record.response.UserDTO;
import com.remotesync.application.user.record.response.UserProfileDTO;
import com.remotesync.kernel.security.jwt.userPrincipal.UserPrincipal;
import jakarta.mail.MessagingException;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public interface UserService {
    AssociateProfileDTO getAssociateProfile(GlobalDTO globalDTO);
    UserProfileDTO getMyProfile(GlobalDTO globalDTO);
    UserProfileDTO updateMyProfile(UpdateUserProfileDTO updateUserProfileDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    Integer getRcCountTotalAssociates(String role);
    // IT WAS BEFORE UserDropDownDTO
    List<UserDTO> getRCUsersByName(String name);
    LoginResponseDTO refreshToken(UserPrincipal userPrincipal);
    //List<UserDTO> getRcAllAssociatesWithoutAssignedRotation(RcSearchAssociateDTO rcSearchAssociateDTO);
    Boolean recoverPassword(RecoverPasswordDTO recoverPasswordDTO) throws MessagingException;

    LoginResponseDTO resetPassword(GlobalDTO globalDTO, ResetPasswordDTO resetPasswordDTO) throws MessagingException;

    AssociateProfileDTO associateUpdateProfile(GlobalDTO globalDTO, AssociateUpdateProfileDTO associateUpdateProfileDTO);
}
