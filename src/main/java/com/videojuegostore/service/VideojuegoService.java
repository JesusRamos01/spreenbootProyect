package com.videojuegostore.service;

import org.springframework.stereotype.Service;
import com.videojuegostore.domain.Videojuego;

import java.util.ArrayList;
import java.util.List;

@Service
public class VideojuegoService {

    public List<Videojuego> buscarDestacados() {
        
        List<Videojuego> destacados = new ArrayList<>();

        destacados.add(new Videojuego("Among Us", "/img/amoung us.jpg", "Juego multijugador de deducción social en el espacio."));
        destacados.add(new Videojuego("Call of Duty", "/img/call of duty.webp", "Shooter en primera persona con acción bélica intensa."));
        destacados.add(new Videojuego("GTA 5", "/img/gta5.webp", "Mundo abierto, crimen y aventuras en Los Santos."));
        destacados.add(new Videojuego("Minecraft", "/img/minecraft.webp", "Construcción, supervivencia y creatividad en bloques."));
        destacados.add(new Videojuego("Valorant", "/img/valorant.jpg", "Shooter táctico multijugador con habilidades únicas."));
        destacados.add(new Videojuego("Resident Evil", "/img/resident evil.webp", "Horror y supervivencia contra zombis y criaturas mutantes."));

        return destacados;
    }

    public List<Videojuego> obtenerTodos() {
        List<Videojuego> all = new ArrayList<>();

        all.add(new Videojuego("Among Us", "/img/amoung us.jpg", "Juego multijugador de deducción social en el espacio."));
        all.add(new Videojuego("Asphalt 8", "/img/asphal8.jpg", "Carreras de autos con gráficos espectaculares y acrobacias."));
        all.add(new Videojuego("Call of Duty", "/img/call of duty.webp", "Shooter en primera persona con acción bélica intensa."));
        all.add(new Videojuego("Counter Strike", "/img/couter strike.webp", "Clásico juego de disparos táctico por equipos."));
        all.add(new Videojuego("FIFA 14", "/img/fifa14.jpg", "Simulador de fútbol con licencias oficiales y modos variados."));
        all.add(new Videojuego("Gears of War", "/img/gears of war.avif", "Acción y disparos en tercera persona contra criaturas alienígenas."));
        all.add(new Videojuego("GTA 5", "/img/gta5.webp", "Mundo abierto, crimen y aventuras en Los Santos."));
        all.add(new Videojuego("Halo 5", "/img/hallo 5.webp", "Shooter futurista con campaña épica y multijugador."));
        all.add(new Videojuego("Hollow Knight", "/img/hollow knigth.avif", "Aventura y exploración en un mundo subterráneo misterioso."));
        all.add(new Videojuego("Minecraft", "/img/minecraft.webp", "Construcción, supervivencia y creatividad en bloques."));
        all.add(new Videojuego("Resident Evil", "/img/resident evil.webp", "Horror y supervivencia contra zombis y criaturas mutantes."));
        all.add(new Videojuego("Valorant", "/img/valorant.jpg", "Shooter táctico multijugador con habilidades únicas."));

        return all;
    }
}
