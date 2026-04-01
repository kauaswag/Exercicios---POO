public class Circunferencia extends Forma {
    private float raio;

    public Circunferencia(float raio) {
        this.raio = raio;
    }

    @Override
    public float area() {
        return (float) (Math.PI * Math.pow(raio, 2));
    }

    @Override
    public void mostra() {
        System.out.println("Circunferência de raio: " + raio);
        System.out.println("Área: " + area());
        System.out.println("Perímetro: " + perimetro());
    }

    @Override
    public float perimetro() {
        return (float) (2 * Math.PI * raio);
    }
}