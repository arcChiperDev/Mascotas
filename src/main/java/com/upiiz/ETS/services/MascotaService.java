package com.upiiz.ETS.services;

//Extends - Herencia - Heredar las propiedades de otra clase
//Implements - Usar o implementar los metodos de otra clase

import com.upiiz.ETS.models.Mascota;
import com.upiiz.ETS.repositories.MascotaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MascotaService implements MascotaRepository {
    //Requerimos
    //2.- Acceso a un listado en MEMORIA - Este si

    private List<Mascota> mascotas;
    private int lastId = 0;

    public MascotaService() {
        //Evitar en NULL pointer Exception
        mascotas = new ArrayList<Mascota>();
        mascotas.add(new Mascota(1,"Pluto",5,"Mascota Mick"));
        mascotas.add(new Mascota(2,"Firulais",8,"Un perro muy noble"));
        mascotas.add(new Mascota(3,"Scoby Doo",8,"Perro miedoso que resuelve"));
        lastId=3;
    }

    @Override
    public void save(Mascota mascota) {
        lastId++;
        mascota.setId(lastId);
        mascotas.add(mascota);
    }

    @Override
    public List<Mascota> findAll() {
        return mascotas;
    }

    //Investigamos programacion FUNCIONAL
    @Override
    public Mascota getMascota(int id) {
        return mascotas.stream()
                .filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void delete(int id) {
        mascotas.removeIf(m -> m.getId() == id);
    }

    @Override
    public void update(Mascota mascota) {
        //Como es por referencia, se actualiza en el listado de mascotas
        Mascota m = getMascota(mascota.getId());
        if (m != null) {
            m.setNombre(mascota.getNombre());
            m.setEdad(mascota.getEdad());
            m.setObservaciones(mascota.getObservaciones());
        }
    }

    //Metodos extras para usar en la API REST
    public Mascota saveApi(Mascota mascota) {
        save(mascota);
        return mascota;
    }

    public boolean deleteApi(int id) {
        Mascota mascota = getMascota(id);
        if (mascota == null) {
            return false;
        }
        delete(id);
        return true;
    }

    public Mascota updateApi(Mascota mascota) {
        Mascota mascotaEncontrada = getMascota(mascota.getId());
        if (mascotaEncontrada == null) {
            return null;
        }
        update(mascota);
        return getMascota(mascota.getId());
    }
}
