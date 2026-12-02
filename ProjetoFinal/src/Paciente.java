import java.time.LocalDate;
import java.time.Period;
import java.util.concurrent.atomic.AtomicLong;

public class Paciente {
    private static final AtomicLong GERADOR_CODIGO = new AtomicLong(0);
    private int codigoPaciente;
    private String nome;
    private LocalDate dataNascimento;
    private String cpf;
    private int idade = 0;

    public Paciente(String nome, LocalDate dataNascimento, String cpf) {
        this.codigoPaciente = (int) GERADOR_CODIGO.incrementAndGet();
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        setIdade(idade);
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            System.out.println("o cpf é obrigatorio");
        } else {
            this.cpf = cpf;
        }
    }

    public void setIdade(int idade) { // calcular idade
        idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        this.idade = idade;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            System.out.println("data de nascimento invalida");
        } else {
            this.dataNascimento = dataNascimento;
        }
    }




}
