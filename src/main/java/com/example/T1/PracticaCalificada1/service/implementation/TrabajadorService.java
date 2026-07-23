package com.example.T1.PracticaCalificada1.service.implementation;

import com.example.T1.PracticaCalificada1.ITrabajadorService;
import com.example.T1.PracticaCalificada1.model.Trabajador;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrabajadorService implements ITrabajadorService {

    private List<Trabajador> listaTrabajadores = new ArrayList<>();
    private int contadorId =1;

    @PostConstruct
    public void init() {
        // Inicialización de los 5 trabajadores con el Patrón Builder
        Trabajador t1 = Trabajador.builder()
                .nombres("Aarón")
                .apellidos("Capillo")
                .cargo("Desarrollador Backend")
                .salario(4500.0)
                .estado("Activo")
                .build();

        Trabajador t2 = Trabajador.builder()
                .nombres("María")
                .apellidos("Gómez")
                .cargo("Diseñadora UX")
                .salario(3800.0)
                .estado("Activo")
                .build();

        Trabajador t3 = Trabajador.builder()
                .nombres("Carlos")
                .apellidos("López")
                .cargo("Analista QA")
                .salario(3200.0)
                .estado("Inactivo")
                .build();

        Trabajador t4 = Trabajador.builder()
                .nombres("Ana")
                .apellidos("Torres")
                .cargo("Scrum Master")
                .salario(5000.0)
                .estado("Activo")
                .build();

        Trabajador t5 = Trabajador.builder()
                .nombres("Luis")
                .apellidos("Ramos")
                .cargo("Desarrollador Frontend")
                .salario(4000.0)
                .estado("Inactivo")
                .build();

        // Guardamos los objetos construidos en la lista
        guardar(t1);
        guardar(t2);
        guardar(t3);
        guardar(t4);
        guardar(t5);
    }

    @Override
    public List<Trabajador> listarTodos() {
        return listaTrabajadores;
    }

    @Override
    public List<Trabajador> buscarPorFiltro(String criterio) {
        if (criterio == null || criterio.trim().isEmpty()) {
            return listaTrabajadores;
        }
        String filtro = criterio.toLowerCase();

        return listaTrabajadores.stream()
                .filter(t -> t.getNombres().toLowerCase().contains(filtro) ||
                        t.getApellidos().toLowerCase().contains(filtro) ||
                        t.getCargo().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }

    @Override
    public Trabajador obtenerPorId(Integer id) {
        return listaTrabajadores.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);

    }

    @Override
    public void guardar(Trabajador trabajador) {
        if (trabajador.getId() == null) {
            // --- CASO 1: REGISTRO NUEVO ---
            trabajador.setId(contadorId++);
            listaTrabajadores.add(trabajador);
        } else {
            // --- CASO 2: EDICIÓN / ACTUALIZACIÓN ---
            for (int i = 0; i < listaTrabajadores.size(); i++) {
                if (listaTrabajadores.get(i).getId().equals(trabajador.getId())) {
                    listaTrabajadores.set(i, trabajador);
                    break;
                }
            }
        }
    }

    @Override
    public void eliminar(Integer id) {
        listaTrabajadores.removeIf(t -> t.getId().equals(id));
    }

}
