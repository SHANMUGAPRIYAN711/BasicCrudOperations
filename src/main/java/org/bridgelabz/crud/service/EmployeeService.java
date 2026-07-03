package org.bridgelabz.crud.service;

import org.bridgelabz.crud.dto.EmployeeRequestDTO;
import org.bridgelabz.crud.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDTO createEmployee(
            EmployeeRequestDTO requestDTO);

    EmployeeResponseDTO getEmployeeById(Long id);

    List<EmployeeResponseDTO> getAllEmployees();

    EmployeeResponseDTO updateEmployee(
            Long id,
            EmployeeRequestDTO requestDTO);

    void deleteEmployee(Long id);
}