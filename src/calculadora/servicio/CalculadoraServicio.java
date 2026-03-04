package calculadora.servicio;

public class CalculadoraServicio {

    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    public double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public double raiz(double numero) {
        if (numero < 0) {
            throw new ArithmeticException("Raíz indefinida para número negativo");
        }
        return Math.sqrt(numero);
    }

    public double logaritmo(double numero) {
        if (numero <= 0) {
            throw new ArithmeticException("Logaritmo indefinido");
        }
        return Math.log10(numero);
    }
}
