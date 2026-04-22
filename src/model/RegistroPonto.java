package model;

import java.time.LocalDate; [cite: 87]
import java.time.LocalDateTime; [cite: 87]
import java.time.format.DateTimeFormatter;

public class RegistroPonto {
    private long idRegPonto; [cite: 44]
    private Funcionario func; [cite: 44]
    private LocalDate dataRegistro; [cite: 44]
    private LocalDateTime horaEntrada; [cite: 45]
    private LocalDateTime horaSaida; [cite: 46]

    public long getIdRegPonto() { return idRegPonto; } [cite: 47]
    public void setIdRegPonto(long idRegPonto) { this.idRegPonto = idRegPonto; } [cite: 48]
    public Funcionario getFunc() { return func; } [cite: 49]
    public void setFunc(Funcionario func) { this.func = func; } [cite: 50]
    public LocalDate getDataRegistro() { return dataRegistro; } [cite: 51]
    public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; } [cite: 52]
    public LocalDateTime getHoraEntrada() { return horaEntrada; } [cite: 53]
    public void setHoraEntrada(LocalDateTime horaEntrada) { this.horaEntrada = horaEntrada; } [cite: 54]
    public LocalDateTime getHoraSaida() { return horaSaida; } [cite: 55]
    public void setHoraSaida(LocalDateTime horaSaida) { this.horaSaida = horaSaida; } [cite: 56]

    public void apresentarRegistroPonto() { [cite: 88, 90]
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter hf = DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("=================================="); [cite: 109]
        System.out.println("Funcionário: " + func.getNome()); [cite: 108]
        System.out.println("Data de Registro: " + dataRegistro.format(dtf)); [cite: 108]
        System.out.println("Hora de Entrada: " + horaEntrada.format(hf)); [cite: 108]
        if (horaSaida != null) {
            System.out.println("Hora de Saída: " + horaSaida.format(hf)); [cite: 122]
        }
    }
}