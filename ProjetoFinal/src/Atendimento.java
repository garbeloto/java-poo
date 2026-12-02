import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

public class Atendimento {
    private static final AtomicLong GERADOR_ID_ATENDIMENTO = new AtomicLong(0);
    private int idAtendimento;
    private LocalDateTime dataHora = LocalDateTime.now();
    private String tipoAtendimento;
    private String DescricaoQueixa;
    private String SituacaoAtual;
    private Paciente paciente;

    public Atendimento(int idAtendimento, LocalDateTime dataHora, String tipoAtendimento, String descricaoQueixa,
            String situacaoAtual, Paciente paciente) {
        this.idAtendimento = (int) GERADOR_ID_ATENDIMENTO.incrementAndGet();
        this.dataHora = dataHora;
        this.tipoAtendimento = tipoAtendimento;
        DescricaoQueixa = descricaoQueixa;
        SituacaoAtual = situacaoAtual;
        this.paciente = paciente;
    }
    DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataHoraFormatada = dataHora.format(formatoBR); //data e horas formatadas

}
