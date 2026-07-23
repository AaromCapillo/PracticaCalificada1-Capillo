package com.example.T1.PracticaCalificada1;

import com.example.T1.PracticaCalificada1.model.Trabajador;

import java.util.List;

public interface ITrabajadorService {

    // Obtener la lista completa de trabajadores
    List<Trabajador> listarTodos();

    // Filtro de búsqueda por nombre, apellido o cargo
    List<Trabajador> buscarPorFiltro(String criterio);

    // Buscar un trabajador específico por su ID (para cargar los datos al editar)
    Trabajador obtenerPorId(Integer id);

    // Registrar un nuevo trabajador o actualizar uno existente
    void guardar(Trabajador trabajador);

    // Eliminar un trabajador por su ID
    void eliminar(Integer id);
}
