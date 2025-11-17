package funcionarioApi;

import model.Funcionario;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FuncionarioApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(FuncionarioApiApplication.class, args);

        Funcionario f1 = new Funcionario();
        f1.setNome("Mickeias Coelho");
        f1.setSalario(1520.00);
        f1.setCargo("Desenvolvedor");
        f1.setAnosExperiencia(2);
        f1.apresentar();
        System.out.println();

        Funcionario f2 = new Funcionario("Mickeias Coelho");
        f2.setSalario(1520.00);
        f2.setCargo("Desenvolvedor");
        f2.setAnosExperiencia(2);
        f2.apresentar();

        System.out.println();
        Funcionario f3 = new Funcionario("Mickeias Coelho", 2, 3500);
        f3.setCargo("Desenvolvedor");
        f3.apresentar();
        System.out.println();

        Funcionario f4 = new Funcionario("Mickeias Coelho", 2, 3500, "Analista de Sistemas");
        System.out.println("Funcionário sem aumento de salário:");
        f4.apresentar();
        System.out.println();
        f4.aumentarSalario(20);
        System.out.println("Funcionário com aumento de salário:");
        f4.apresentar();
        System.out.println();

        new Funcionario("Mickeias Coelho", 2, 3500, "Analista de Sistemas").aumentarSalario(20);
    }
}
