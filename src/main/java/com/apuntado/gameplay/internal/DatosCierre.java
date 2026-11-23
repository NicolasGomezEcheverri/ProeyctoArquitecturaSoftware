package com.apuntado.gameplay.internal;

import com.apuntado.shared.Carta;
import java.util.Map;

/**
 * Lo necesario para registrar un cierre valido en una sola transaccion.
 * {@code terminaAlCerrar} viene de la regla de la modalidad: si es true, el
 * cierre termina la partida (Clasica).
 */
record DatosCierre(int partidaId, int rondaId, int ronda, int cerradorId, String modalidad,
        Carta descarte, Map<Integer, Integer> penalizaciones, boolean terminaAlCerrar) {

    DatosCierre {
        penalizaciones = Map.copyOf(penalizaciones);
    }
}