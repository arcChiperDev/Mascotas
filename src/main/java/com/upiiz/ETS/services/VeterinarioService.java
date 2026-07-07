package com.upiiz.ETS.services;

//Extends - Herencia - Heredar las propiedades de otra clase
//Implements - Usar o implementar los metodos de otra clase

import com.upiiz.ETS.models.Veterinario;
import com.upiiz.ETS.repositories.VeterinarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VeterinarioService implements VeterinarioRepository {
    //Requerimos
    //1.- Acceso a una base de datos - Aun no
    //2.- Acceso a un listado en MEMORIA - Este si

    private List<Veterinario> veterinarios;
    private int lastId = 0;

    public VeterinarioService() {
        //Evitar en NULL pointer Exception
        veterinarios = new ArrayList<Veterinario>();
        veterinarios.add(new Veterinario(1,"Ana Lopez","Medicina general","555-100-2000","ana@veterinaria.com"));
        veterinarios.add(new Veterinario(2,"Carlos Perez","Cirugia","555-200-3000","carlos@veterinaria.com"));
        veterinarios.add(new Veterinario(3,"Maria Garcia","Dermatologia","555-300-4000","maria@veterinaria.com"));
        lastId=3;
    }

    @Override
    public void save(Veterinario veterinario) {
        lastId++;
        veterinario.setId(lastId);
        veterinarios.add(veterinario);
    }

    @Override
    public List<Veterinario> findAll() {
        return veterinarios;
    }

    //Investigamos programacion FUNCIONAL
    @Override
    public Veterinario getVeterinario(int id) {
        return veterinarios.stream()
                .filter(v -> v.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void delete(int id) {
        veterinarios.removeIf(v -> v.getId() == id);
    }

    @Override
    public void update(Veterinario veterinario) {
        //Como es por referencia, se actualiza en el listado de veterinarios
        Veterinario v = getVeterinario(veterinario.getId());
        if (v != null) {
            v.setNombre(veterinario.getNombre());
            v.setEspecialidad(veterinario.getEspecialidad());
            v.setTelefono(veterinario.getTelefono());
            v.setCorreo(veterinario.getCorreo());
        }
    }

    //Metodos extras para usar en la API REST
    public Veterinario saveApi(Veterinario veterinario) {
        save(veterinario);
        return veterinario;
    }

    public boolean deleteApi(int id) {
        Veterinario veterinario = getVeterinario(id);
        if (veterinario == null) {
            return false;
        }
        delete(id);
        return true;
    }

    public Veterinario updateApi(Veterinario veterinario) {
        Veterinario veterinarioEncontrado = getVeterinario(veterinario.getId());
        if (veterinarioEncontrado == null) {
            return null;
        }
        update(veterinario);
        return getVeterinario(veterinario.getId());
    }
}
