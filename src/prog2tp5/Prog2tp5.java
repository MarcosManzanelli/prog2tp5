/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package prog2tp5;

public class Prog2tp5 {

    public static void main(String[] args) {
        // Ejercicio1
        System.out.println("\nEjercicio1:\n");
        Titular t1 = new Titular("Marcos", "1234556");
        Titular t2 = new Titular("Gabriel", "6532234");
        Pasaporte p1 = new Pasaporte("A1B2C3", "2000-01-01", t1, "Fotodeperfil.jpg", "JPG");
        
        t1.setPasaporte(p1);
        System.out.println(t1);
        System.out.println(t2);
        
        // Ejercicio2
        System.out.println("\nEjercicio2:\n");
        Usuario u1 = new Usuario("Marocs", "123456");
        Bateria b1 = new Bateria("Sony", "5000mAh");
        Celular c1 = new Celular("12341443143", "Motorola", "G20", b1);
        
        u1.setCelular(c1);
        System.out.println(u1);
        
        // Ejercicio3
        System.out.println("\nEjercicio3:\n");
        
        Editorial editorial = new Editorial("Los cocos", "Av siempre viva 123");
        Autor autor = new Autor("Pepe", "Frances");
        Libro libro = new Libro("Un día en la playa", "asde21312fd", editorial, autor);
        
        System.out.println(editorial);
        System.out.println(autor);
        System.out.println(libro);
        
        // Ejercicio4
        System.out.println("\nEjercicio4:\n");
        
        Banco banco = new Banco("Macro", "1201029128");
        TarjetaDeCredito tc1 = new TarjetaDeCredito("1278349867123489", "07-31", banco);
        Cliente cliente = new Cliente("Marcos", "132324143");
        
        cliente.setTc(tc1);
        System.out.println(cliente);
        
        // Ejercicio5
        System.out.println("\nEjercicio5:\n");
        
        PlacaMadre pm = new PlacaMadre("ASUS ROG STRIX", "Z790");
        Computadora c = new Computadora("Dell", "SN12345", pm);
        Propietario p = new Propietario("María López", "44556677");
        
        System.out.println(p);
        p.setComputadora(c);

        System.out.println(p);
        
        // Ejercicio6
        System.out.println("\nEjercicio6:\n");
        
        Mesa mesa = new Mesa("13", 3);
        Cliente6 clienteReserva = new Cliente6("Pedro", "3513005955");
        Reserva reserva = new Reserva("2025-10-02", "19:00", clienteReserva, mesa);
        
        System.out.println(reserva);
        
        // Ejercicio7
        System.out.println("\nEjercicio7:\n");
        
        Motor motor = new Motor("V8", "a123d34f");
        Vehiculo vehiculo = new Vehiculo("AV123RE", "Corsa", motor);
        Conductor conductor = new Conductor("Marcos", "B1", vehiculo);
        
        System.out.println(conductor);
        
        // Ejercicio8
        System.out.println("\nEjercicio8:\n");
        
        Usuario8 usuario8 = new Usuario8("Marcos", "Marcos@utn.com.ar");
        Documento documento = new Documento("Resumen", "Pagos", "12345aae", "2025-10-03", usuario8);
        
        System.out.println(documento);
        
        // Ejercicio9
        System.out.println("\nEjercicio9:\n");
        
        Paciente paciente = new Paciente("Marcos", "Apross");
        Profesional profesional = new Profesional("dr. Juan", "Nutricionista");
        CitaMedica citaMedica = new CitaMedica("2025-10-01", "08:00", paciente, profesional);
        
        System.out.println(citaMedica);
        
        // Ejercicio10
        System.out.println("\nEjercicio10:\n");
        
        CuentaBancaria cuentaBancaria = new CuentaBancaria("21766712878734", 10000, "123nfd", "Hace dos días");
        Titular10 titular10 = new Titular10("Marcos", "12123445");
        
        titular10.setCuentaBancaria(cuentaBancaria);
        System.out.println(titular10);
        
        // Ejercicio11
        System.out.println("\nEjercicio11:\n");
        
        Artista artista = new Artista("pink floyd", "rock");
        Cancion cancion = new Cancion("time", artista);
        
        Reproductor r = new Reproductor();
        r.reproducir(cancion);
        
        // Ejercicio12
        System.out.println("\nEjercicio12:\n");
        
        Contribuyente contribuyente = new Contribuyente("María Pérez", "27-12345678-9");
        Impuesto i = new Impuesto(100000.0, contribuyente);

        Calculadora calc = new Calculadora();
        calc.calcular(i);
        
        // Ejercicio13
        System.out.println("\nEjercicio13:\n");
        
        Usuario13 u13 = new Usuario13("Ana Gómez", "ana@gmail.com");
        GeneradorQR gen = new GeneradorQR();

        gen.generar("ana@gmail.com|TS:1730592000", u13);
        
        // Ejercicio14
        System.out.println("\nEjercicio14:\n");
        
        Proyecto proyecto = new Proyecto("Trailer Producto", 90);
        EditorVideo editor = new EditorVideo();
        editor.exportar("mp4", proyecto);
    }

}
