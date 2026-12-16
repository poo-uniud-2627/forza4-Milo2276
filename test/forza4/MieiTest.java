// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: il giocatore che inizia è sempre il rosso. In questo caso può essere che getTurno() sia null o giallo
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: non inizializza correttamente la griglia e potrebbe lasciare alcune caselle occupate.
    @Test
    void grigliaVuota() {
        Forza4 p = new Forza4();
        for (int r = 0; r < Forza4.RIGHE; r++) {
            for (int c = 0; c < Forza4.COLONNE; c++) {
                assertNull(p.get(r, c));
            }
        }
    }

    // Perché: non cambia turno dopo una mossa e potrebbe lasciare giocare sempre lo stesso giocatore.
    @Test
    void cambioTurno() {
        Forza4 p = new Forza4();

        p.gioca(0);

        assertEquals(Disco.GIALLO, p.getTurno());

        p.gioca(1);

        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: inserisce i dischi dall'alto verso il basso e potrebbe occupare la casella sbagliata.
    @Test
    void discoCadeVersoIlBasso() {
        Forza4 p = new Forza4();

        p.gioca(0);
        p.gioca(0);

        assertEquals(Disco.ROSSO, p.get(0, 0));
        assertEquals(Disco.GIALLO, p.get(1, 0));
        assertNull(p.get(2, 0));
    }

    // Perché: non controlla i limiti della colonna e potrebbe accettare una mossa fuori dalla griglia.
    @Test
    void colonnaFuoriLimiti() {
        Forza4 p = new Forza4();

        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(Forza4.COLONNE));
        assertTrue(p.isValida(0));
    }

    // Perché: non riconosce una partita ancora in corso e potrebbe considerarla finita dopo una sola mossa.
    @Test
    void partitaAncoraInCorso() {
        Forza4 p = new Forza4();

        p.gioca(0);

        assertFalse(p.isFinita());
        assertNull(p.getVincitore());
    }
}
