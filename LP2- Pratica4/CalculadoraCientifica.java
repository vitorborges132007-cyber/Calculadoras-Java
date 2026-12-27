public class CalculadoraCientifica extends Calculadora {
    public float sen(float angle){
        return (float) Math.sin(Math.toRadians(angle));
    }

    public float cos(float angle){
        return (float) Math.cos(Math.toRadians(angle));
    }

    public float tan(float angle){
        return (float) Math.tan(Math.toRadians(angle));
    }

    public float logaritmo(float x, float base){
        return (float) (Math.log(x) / Math.log(base));
    }

    public float root(float x){
        return Math.sqrt(x);
    }
}