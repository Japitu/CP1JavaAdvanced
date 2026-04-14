package br.com.fiap.cp1.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SENIOR")
public class FuncionarioSenior extends Funcionario {

    @Column(name = "VL_BONUS")
    private double bonus;


    public FuncionarioSenior() {}

    public FuncionarioSenior(String nome, double horasTrabalhadas, double valorHora, double bonus) {
        super(nome, horasTrabalhadas, valorHora);
        this.bonus = bonus;
    }


    @Override
    public double calcularSalario() {
        double salarioBase = super.calcularSalario();
        long quantidadeBonuses = (long) Math.floor(getHorasTrabalhadas() / 15);
        return salarioBase + (quantidadeBonuses * bonus);
    }


    @Override
    public void imprimirInformacao() {
        System.out.println("====================================");
        System.out.println("  INFORMAÇÕES - FUNCIONÁRIO SÊNIOR");
        System.out.println("====================================");
        System.out.println("  Nome              : " + getNome());
        System.out.println("  Horas Trabalhadas : " + getHorasTrabalhadas() + "h");
        System.out.println("  Valor por Hora    : R$ " + String.format("%.2f", getValorHora()));
        System.out.println("  Bônus por 15h     : R$ " + String.format("%.2f", bonus));
        long qtdBonus = (long) Math.floor(getHorasTrabalhadas() / 15);
        System.out.println("  Qtd. de Bônus     : " + qtdBonus + "x");
        System.out.println("  Salário Final     : R$ " + String.format("%.2f", calcularSalario()));
        System.out.println("====================================");
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }
}
