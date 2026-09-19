package com.akps.demo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akps.demo.dto.request.RoleRequest;
import com.akps.demo.dto.response.RoleResponse;
import com.akps.demo.repository.RoleRepository;
import com.akps.demo.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
	
	@Autowired
	private RoleRepository roleRepository;

	@Override
	public RoleResponse createRole(RoleRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RoleResponse> getAllRoles() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RoleResponse getRoleById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RoleResponse updateRole(Long id, RoleRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteRole(Long id) {
		// TODO Auto-generated method stub
		
	}

}
