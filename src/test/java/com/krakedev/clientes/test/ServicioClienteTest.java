package com.krakedev.clientes.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.clientes.entidades.Cliente;
import com.krakedev.clientes.services.ServicioCliente;

public class ServicioClienteTest {

	private ServicioCliente servicio;

	@BeforeEach
	public void setUp() {
		servicio = new ServicioCliente();
	}

	// ========================
	// CREAR
	// ========================

	@Test
	public void testCrearCliente() {

		Cliente c = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		Cliente creado = servicio.crear(c);

		assertNotNull(creado);

		assertEquals("123", creado.getCedula());
		assertEquals("Dennis", creado.getNombre());
		assertEquals("Sanchez", creado.getApellido());
		assertEquals("dennis@gmail.com", creado.getEmail());

		assertEquals(1, servicio.listar().size());

		assertTrue(servicio.listar().contains(c));
	}

	@Test
	public void testNoCrearClienteDuplicado() {

		Cliente c1 = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		Cliente c2 = new Cliente(
				"123",
				"Juan",
				"Perez",
				"juan@gmail.com");

		servicio.crear(c1);

		Cliente resultado = servicio.crear(c2);

		assertNull(resultado);

		assertEquals(1, servicio.listar().size());

		assertEquals(
				"Dennis",
				servicio.listar().get(0).getNombre());
	}

	// ========================
	// BUSCAR
	// ========================

	@Test
	public void testBuscarClienteExistente() {

		Cliente c = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		servicio.crear(c);

		Cliente encontrado = servicio.buscarPorCedula("123");

		assertNotNull(encontrado);

		assertEquals("123", encontrado.getCedula());
		assertEquals("Dennis", encontrado.getNombre());
		assertEquals("Sanchez", encontrado.getApellido());
		assertEquals("dennis@gmail.com", encontrado.getEmail());
	}

	@Test
	public void testBuscarClienteNoExistente() {

		Cliente encontrado = servicio.buscarPorCedula("999");

		assertNull(encontrado);
	}

	// ========================
	// ACTUALIZAR
	// ========================

	@Test
	public void testActualizarCliente() {

		Cliente c = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		servicio.crear(c);

		Cliente actualizado = new Cliente(
				"123",
				"Carlos",
				"Lopez",
				"carlos@gmail.com");

		Cliente resultado =
				servicio.actualizar("123", actualizado);

		assertNotNull(resultado);

		assertEquals("123", resultado.getCedula());
		assertEquals("Carlos", resultado.getNombre());
		assertEquals("Lopez", resultado.getApellido());
		assertEquals("carlos@gmail.com", resultado.getEmail());
	}

	@Test
	public void testActualizarClienteNoExistente() {

		Cliente actualizado = new Cliente(
				"999",
				"Carlos",
				"Lopez",
				"carlos@gmail.com");

		Cliente resultado =
				servicio.actualizar("999", actualizado);

		assertNull(resultado);
	}

	// ========================
	// ELIMINAR
	// ========================

	@Test
	public void testEliminarCliente() {

		Cliente c = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		servicio.crear(c);

		boolean eliminado = servicio.eliminar("123");

		assertTrue(eliminado);

		assertEquals(0, servicio.listar().size());

		assertNull(servicio.buscarPorCedula("123"));
	}

	@Test
	public void testEliminarClienteNoExistente() {

		boolean eliminado = servicio.eliminar("999");

		assertFalse(eliminado);
	}

	// ========================
	// LISTAR
	// ========================

	@Test
	public void testListarClientes() {

		servicio.crear(
				new Cliente(
						"1",
						"A",
						"A",
						"a@gmail.com"));

		servicio.crear(
				new Cliente(
						"2",
						"B",
						"B",
						"b@gmail.com"));

		assertNotNull(servicio.listar());

		assertEquals(2, servicio.listar().size());

		assertEquals(
				"1",
				servicio.listar().get(0).getCedula());

		assertEquals(
				"2",
				servicio.listar().get(1).getCedula());
	}

	// ========================
	// IMPRIMIR
	// ========================

	@Test
	public void testImprimirCliente() {

		Cliente c = new Cliente(
				"123",
				"Dennis",
				"Sanchez",
				"dennis@gmail.com");

		java.io.ByteArrayOutputStream salida =
				new java.io.ByteArrayOutputStream();

		System.setOut(new java.io.PrintStream(salida));

		c.imprimir();

		String resultado = salida.toString();

		assertNotNull(resultado);

		assertTrue(resultado.contains("123"));
		assertTrue(resultado.contains("Dennis"));
		assertTrue(resultado.contains("Sanchez"));
		assertTrue(resultado.contains("dennis@gmail.com"));
	}
}