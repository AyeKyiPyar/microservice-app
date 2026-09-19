package com.akps.demo.service;

import java.util.List;

import com.akps.demo.dto.request.RoleRequest;
import com.akps.demo.dto.response.RoleResponse;

public interface RoleService {
	
	RoleResponse createRole(RoleRequest request);

    List<RoleResponse> getAllRoles();

    RoleResponse getRoleById(Long id);

    RoleResponse updateRole(Long id, RoleRequest request);

    void deleteRole(Long id);

}
