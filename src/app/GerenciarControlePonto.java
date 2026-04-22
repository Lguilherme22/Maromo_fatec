package app;

import model.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class GerenciarControlePonto {
    public static void main(String[] args) throws InterruptedException { [cite: 32]
        
        Gerente gerente = new Gerente(); [cite: 92]
        gerente.setNome("João Silva"); [cite: 108]
        
        Secretaria secretaria = new Secretaria(); [cite: 93]
        secretaria.setNome("Maria Oliveira"); [cite: 114]
        
        Operador operador = new Operador(); [cite: 94]
        operador.setNome("Pedro Santos"); [cite: 110]

        RegistroPonto reg1 = new RegistroPonto(); [cite: 98]
        reg1.setFunc(gerente); [cite: 97]
        reg1.setDataRegistro(LocalDate.now());
        reg1.setHoraEntrada(LocalDateTime.now());
        reg1.apresentarRegistroPonto();
        Thread.sleep(1000); [cite: 104]

        RegistroPonto reg2 = new RegistroPonto(); [cite: 98]
        reg2.setFunc(operador); [cite: 99]
        reg2.setDataRegistro(LocalDate.now());
        reg2.setHoraEntrada(LocalDateTime.now());
        reg2.apresentarRegistroPonto();
        Thread.sleep(1000); [cite: 104]

        RegistroPonto reg3 = new RegistroPonto(); [cite: 98]
        reg3.setFunc(secretaria); [cite: 100]
        reg3.setDataRegistro(LocalDate.now());
        reg3.setHoraEntrada(LocalDateTime.now());
        reg3.apresentarRegistroPonto();
        Thread.sleep(1000); [cite: 104]

        reg1.setHoraSaida(LocalDateTime.now()); [cite: 101]
        reg1.apresentarRegistroPonto();
        Thread.sleep(1000); [cite: 104]

        reg2.setHoraSaida(LocalDateTime.now()); [cite: 102]
        reg2.apresentarRegistroPonto();
        Thread.sleep(1000); [cite: 104]

        reg3.setHoraSaida(LocalDateTime.now()); [cite: 103]
        reg3.apresentarRegistroPonto();
    }
}