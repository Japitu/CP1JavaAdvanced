package br.com.fiap.cp1.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("GERENTE")
public class FuncionarioGerente extends Funcionario {

    @Column(name = "VL_PARTICIPACAO_LUCROS")
    private double participacaoLucros;

    @Column(name = "VL_ADICIONAL_CARGO")
    private double adicionalCargo;


    public FuncionarioGerente() {}

    public FuncionarioGerente(String nome, double horasTrabalhadas, double valorHora,
                               double participacaoLucros, double adicionalCargo) {
        super(nome, horasTrabalhadas, valorHora);
        this.participacaoLucros = participacaoLucros;
        this.adicionalCargo = adicionalCargo;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + participacaoLucros + adicionalCargo;
    }

    @Override
    public void imprimirInformacao() {
        System.out.println("====================================");
        System.out.println("  INFORMAÇÕES - GERENTE");
        System.out.println("====================================");
        System.out.println("  Nome              : " + getNome());
        System.out.println("  Horas Trabalhadas : " + getHorasTrabalhadas() + "h");
        System.out.println("  Valor por Hora    : R$ " + String.format("%.2f", getValorHora()));
        System.out.println("  Participação Lucros: R$ " + String.format("%.2f", participacaoLucros));
        System.out.println("  Adicional de Cargo: R$ " + String.format("%.2f", adicionalCargo));
        System.out.println("  Salário Final     : R$ " + String.format("%.2f", calcularSalario()));
        System.out.println("====================================");
    }


    public double getParticipacaoLucros() { return participacaoLucros; }
    public void setParticipacaoLucros(double participacaoLucros) { this.participacaoLucros = participacaoLucros; }

    public double getAdicionalCargo() { return adicionalCargo; }
    public void setAdicionalCargo(double adicionalCargo) { this.adicionalCargo = adicionalCargo; }
}
