package com.uisrael.tallermotos.dominio.entidades;



// Entidad de dominio: sin Spring ni JPA
public class Usuario {
	private Integer idUsuario;
	private String nombre;
	private String email;
	private String telefono;
	private Rol rol;
	private boolean activo;

	public static Usuario crear(String nombre, String email, String telefono, Rol rol) {
		if (rol == null) throw new IllegalArgumentException("El rol es obligatorio");
		Usuario u = new Usuario();
		u.rol = rol;
		u.activo = true;
		u.actualizar(nombre, email, telefono);
		return u;
	}

	public void actualizar(String nombre, String email, String telefono) {
		if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio");
		this.nombre = nombre;
		this.email = email;
		this.telefono = telefono;
	}

	public boolean tieneRol(Rol... roles) {
		for (Rol r : roles) if (activo && r == rol) return true;
		return false;
	}

	public Integer getIdUsuario() { return idUsuario; }
	public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public Rol getRol() { return rol; }
	public void setRol(Rol rol) { this.rol = rol; }
	public boolean isActivo() { return activo; }
	public void setActivo(boolean activo) { this.activo = activo; }
}
