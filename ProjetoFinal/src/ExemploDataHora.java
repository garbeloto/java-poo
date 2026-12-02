import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ExemploDataHora {
    public static void main(String[] args) {
        LocalDate hoje = LocalDate.now();
        LocalTime agoraHora = LocalTime.now();
        LocalDateTime agora = LocalDateTime.now();

        DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formatado = agora.format(formatoBR);

        System.out.println("Hoje: " + hoje);
        System.out.println("Hora: " + agoraHora);
        System.out.println("Formatado: " + formatado);
    }
}
