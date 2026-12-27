
public class TestesCalc {
    static testSum(){
        Calculadora calc = new Calculadora();
        assert calc.soma(2, 3) == 5;
        assert calc.soma(-2, 3) == 1;
        assert calc.soma(-2, -3) == -5;
        assert calc.soma(0, 0) == 0;
        assert calc.soma(20000, 3) == 20003;

    }

    static testSubtraction(){
        Calculadora calc = new Calculadora();
        assert calc.subtracao(5, 3) == 2;
        assert calc.subtracao(-2, 3) == -5;
        assert calc.subtracao(-2, -3) == 1;
        assert calc.subtracao(0, 0) == 0;
        assert calc.subtracao(20000, 3) == 19997;
    }
    
    static testProduct(){
        Calculadora calc = new Calculadora();
        assert calc.multiplicacao(5, 3) == 15;
        assert calc.multiplicacao(-2, 3) == -6;
        assert calc.multiplicacao(-2, -3) == 6;
        assert calc.multiplicacao(0, 0) == 0;
        assert calc.multiplicacao(20000, 3) == 60000;
    }
    
    static testDivision(){
        Calculadora calc = new Calculadora();
        assert calc.divisao(6, 3) == 2;
        assert calc.divisao(-6, 3) == -2;
        assert calc.divisao(-6, -3) == 2;
        assert calc.divisao(0, 1) == 0;
        assert calc.divisao(20000, 4) == 5000;
    }
    
    static void testDivisionByZero(){
        Calculadora calc = new Calculadora();
        try{
            calc.divisao(6, 0);
            assert false : "Divisão por zero não lançou exceção";
        }catch(ArithmeticException e){
            assert e.getMessage().equals("Divisão por zero não é permitida");
        }
    }
    
    static void testSen(){
        CalculadoraCientifica calc = new CalculadoraCientifica();
        assert calc.sen(30) == 0.5;
        assert calc.sen(45) == 0.707;
        assert calc.sen(60) == 0.866;
    }

    static void testCos(){
        CalculadoraCientifica calc = new CalculadoraCientifica();
        assert calc.cos(60) == 0.5;
        assert calc.cos(45) == 0.707;
        assert calc.cos(30) == 0.866;
    }

    static void testTan(){
        CalculadoraCientifica calc = new CalculadoraCientifica();
        assert calc.tan(45) == 1.0;
        assert calc.tan(60) == 1.732;
        assert calc.tan(30) == 0.577;
    }

    static void testLogaritmo(){
        CalculadoraCientifica calc = new CalculadoraCientifica();
        assert calc.logaritmo(100, 10) == 2.0;
        assert calc.logaritmo(8, 2) == 3.0;
        assert calc.logaritmo(27, 3) == 3.0;
    }

    static void testRoot(){
        CalculadoraCientifica calc = new CalculadoraCientifica();
        assert calc.root(4) == 2.0;
        assert calc.root(9) == 3.0;
        assert calc.root(16) == 4.0;
    }

    static void testSituacao(){
        CalcularadoraNotas calc = new CalculadoraNotas();
        assert calc.situacao(8, 7, 9) == "Aprovado";
        assert calc.situacao(6, 5, 7) == "Recuperação";
        assert calc.situacao(4, 3, 2) == "Reprovado";
        assert calc.situacao(7, 7, "oi") == "Invalido";

        try {
            calc.situacao(11, 12, 8);
            assert false : "Deveria lançar NotaException";
        } catch (NotaException e) {
            assert e.getMessage().equals("Duas ou mais notas inválidas");
    }

    }
    public static void main(String[] args){
        testSum();
        System.out.println("Teste sum passou");
        testSubtraction();
        System.out.println("Teste subtraction passou");
        testProduct();
        System.out.println("Teste product passou");
        testDivision();
        System.out.println("Teste division passou");
    }
}