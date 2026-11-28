package org.utl.concierto.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.utl.concierto.domain.Concierto;
import org.utl.concierto.domain.Usuario;
import org.utl.concierto.repository.ConciertoRepository;
import org.utl.concierto.repository.UsuarioRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Carga datos de demostración cuando la colección todavía está vacía. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarConciertosIniciales(
            ConciertoRepository repository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            // Evita duplicar los diez registros en cada arranque de la aplicación.
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        concierto("Noche de Rock", "Metallica", "2026-12-10", "Foro Sol", "CDMX", "1800", 5000),
                        concierto("Pop Festival", "Dua Lipa", "2026-12-15", "Auditorio Nacional", "CDMX", "1500", 3000),
                        concierto("Rock en Vivo", "Imagine Dragons", "2027-01-12", "Arena Monterrey", "Monterrey", "1200", 4500),
                        concierto("Festival Latino", "Shakira", "2027-02-05", "Estadio Akron", "Guadalajara", "2000", 8000),
                        concierto("Noche Urbana", "Bad Bunny", "2027-02-20", "Estadio GNP", "CDMX", "2500", 10000),
                        concierto("Concierto Indie", "Arctic Monkeys", "2027-03-10", "Auditorio Telmex", "Guadalajara", "1400", 2500),
                        concierto("Electro Fest", "Martin Garrix", "2027-03-25", "Parque Fundidora", "Monterrey", "1700", 6000),
                        concierto("Regional Mexicano", "Christian Nodal", "2027-04-15", "Palenque", "León", "1300", 2000),
                        concierto("Festival de Pop", "Taylor Swift", "2027-05-08", "Estadio GNP", "CDMX", "3000", 12000),
                        concierto("Rock Alternativo", "Coldplay", "2027-06-18", "Estadio BBVA", "Monterrey", "2200", 9000)
                ));
            }

            // Usuario de demostración para validar el acceso desde la aplicación móvil.
            String demoEmail = "demo@conciertos.com";
            if (!usuarioRepository.existsByEmailIgnoreCase(demoEmail)) {
                usuarioRepository.save(new Usuario(
                        "Usuario Demo",
                        demoEmail,
                        passwordEncoder.encode("demo123")
                ));
            }
        };
    }

    private Concierto concierto(String nombre, String artista, String fecha, String lugar,
                                String ciudad, String precio, int boletos) {
        return new Concierto(nombre, artista, LocalDate.parse(fecha), lugar, ciudad,
                new BigDecimal(precio), boletos);
    }
}
