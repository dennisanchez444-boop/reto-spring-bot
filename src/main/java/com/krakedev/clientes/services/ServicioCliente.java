package com.krakedev.clientes.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.krakedev.clientes.entidades.Cliente;

@Service
public class ServicioCliente {

	private List<Cliente> clientes;

	public ServicioCliente() {
		clientes = new ArrayList<>();
	}

	// CREAR
	public Cliente crear(Cliente cliente) {

		Cliente existente = buscarPorCedula(cliente.getCedula());

		if (existente == null) {
			clientes.add(cliente);
			return cliente;
		}

		return null;
	}

	// LISTAR
	public List<Cliente> listar() {
		return clientes;
	}

	// BUSCAR
	public Cliente buscarPorCedula(String cedula) {

		for (Cliente c : clientes) {
			if (c.getCedula().equals(cedula)) {
				return c;
			}
		}

		return null;
	}

	// ACTUALIZAR
	public Cliente actualizar(String cedula, Cliente clienteActualizado) {

		Cliente existente = buscarPorCedula(cedula);

		if (existente != null) {

			existente.setNombre(clienteActualizado.getNombre());
			existente.setApellido(clienteActualizado.getApellido());
			existente.setEmail(clienteActualizado.getEmail());

			return existente;
		}

		return null;
	}

	// ELIMINAR
	public boolean eliminar(String cedula) {

		Cliente cliente = buscarPorCedula(cedula);

		if (cliente != null) {
			clientes.remove(cliente);
			return true;
		}

		return false;
	}
}