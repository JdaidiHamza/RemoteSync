package com.remotesync.application.project.record.response;

import java.util.List;

public record ProjectLargestMembersDTO(
        ProjectDTO projectDTO,
        List<String> usersList,
        Long usersCount
) {

}
