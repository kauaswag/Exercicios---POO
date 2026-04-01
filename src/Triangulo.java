public class Triangulo extends Forma {
    private float base;
    private float altura;

    public Triangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public float area() {
        return (base * altura) / 2;
    }

    public void mostra() {
        System.out.println("Triângulo de base: " + base + " e altura: " + altura);
        System.out.println("Área: " + area());
        System.out.println("Perímetro: " + perimetro());
    }
    
}
