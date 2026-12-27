public class CalculadoraNotas extends Calculadora{
       
    public String situacao(double f1, double f2, double f3)
        throws NotaException {

        int invalidas = 0;

        if (f1 < 0 || f1 > 10) invalidas++;
        if (f2 < 0 || f2 > 10) invalidas++;
        if (f3 < 0 || f3 > 10) invalidas++;

        if (invalidas >= 2) {
            throw new NotaException("Duas ou mais notas inválidas");
        }

        double media = (f1 + f2 + f3) / 3;

        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }
    
    return 0;
}