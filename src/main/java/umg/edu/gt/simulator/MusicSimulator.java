package umg.edu.gt.simulator;

import umg.edu.gt.data_structure.queue.manual.QueueLinked;
import umg.edu.gt.model.Song;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MusicSimulator {
	
    private static final Logger logger = LogManager.getLogger(MusicSimulator.class);
    
    public static void main(String[] args) {
    	
        QueueLinked<Song> highPriority = new QueueLinked<>();
        QueueLinked<Song> normalPriority = new QueueLinked<>();
        QueueLinked<Song> history = new QueueLinked<>();
        
        // 1. Cargamos las canciones (Título, Artista, Duración, Prioridad)
        enqueued(new Song("Blinding Lights", "The Weeknd", 10, 2), highPriority, normalPriority);
        enqueued(new Song("Yellow", "Coldplay", 5, 1), highPriority, normalPriority);
        enqueued(new Song("Creep", "Radiohead", 8, 2), highPriority, normalPriority);
        enqueued(new Song("Starboy", "The Weeknd", 6, 1), highPriority, normalPriority);

        logger.info("--- INICIANDO REPRODUCCIÓN ---");
        logger.info("--- VERIFICANDO PRIORIDAD ---");

        // 2. Procesamos ALTA PRIORIDAD (P1)
        while (!highPriority.isEmpty()) {
            Song current = highPriority.dequeue();
            playSong(current);
            history.enqueue(current); 
        }
          
        // 3. Procesamos la cola NORMAL (P2)
        while (!normalPriority.isEmpty()) {
            Song current = normalPriority.dequeue();
            playSong(current);
            history.enqueue(current); 
        }

        // 4. Mostramos el historial completo al final (UNA SOLA VEZ)
        showHistory(history);

        logger.info("--- TODAS LAS CANCIONES HAN TERMINADO. ---");
    }

    
    private static void enqueued(Song song, QueueLinked<Song> high, QueueLinked<Song> normal) {
        if (song.getPriority() == 1) {
            high.enqueue(song);
            logger.info("[SISTEMA] Agregando a Alta Prioridad: " + song.getTitle());
        } else {
            normal.enqueue(song);
            logger.info("[SISTEMA] Agregando a Prioridad Normal: " + song.getTitle());
        }
    }

    
    private static void playSong(Song song) {
        logger.info("Reproduciendo ahora: " + song.getTitle() + " - " + song.getArtist() + " [P" + song.getPriority() + "]");

        try {
            for (int i = 1; i <= song.getDuration(); i++) {
                Thread.sleep(1000); // Pausa de 1 segundo real
                
                // Lógica de la barra de progreso visual 
                int percentage = (i * 10) / song.getDuration();
                StringBuilder bar = new StringBuilder("[");
                for (int j = 0; j < 10; j++) {
                    bar.append(j < percentage ? "*" : "-");
                }
                bar.append("] " + i + "s / " + song.getDuration() + "s");

                // \r sobreescribe la línea para dar efecto de animación
                System.out.print("\r" + bar.toString());
            }
            System.out.println("\n[LOG] Canción finalizada: " + song.getTitle());
            System.out.println("--------------------------------------------");
            
        } catch (InterruptedException e) {
            logger.error("La reproducción fue interrumpida de forma inesperada.");
        }
    }

    private static void showHistory(QueueLinked<Song> history) {
        System.out.println("\n");
        logger.info("--- GENERANDO HISTORIAL DE SESIÓN ---");
        int count = 1;
        while (!history.isEmpty()) {
            Song s = history.dequeue();
            System.out.println(count + ". " + s.getTitle() + " - " + s.getArtist() + " (P" + s.getPriority() + ")");
            count++;
        }
        System.out.println("--------------------------------------------");
    }
}