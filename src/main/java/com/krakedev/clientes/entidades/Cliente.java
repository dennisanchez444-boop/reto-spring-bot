package com.krakedev.clientes.entidades;

public class Cliente {
	private String cedula;
	private String nombre;
	private String apellido;
	private String email;

	public Cliente(String cedula, String nombre, String apellido, String email) {
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
	}

	public Cliente() {

	}

	public void imprimir() {
		String mensaje = "Cedula: " + cedula + "Nombre: " + nombre + "Apellido: " + apellido + "Email:" + email;
		System.out.println(mensaje);
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
