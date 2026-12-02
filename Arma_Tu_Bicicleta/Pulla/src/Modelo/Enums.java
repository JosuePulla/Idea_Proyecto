package Modelo;

public class Enums {
    public enum Rodado {
        R26("26\""),
        R27_5("27.5\""),
        R29("29\"");

        private final String etiqueta;
        Rodado(String etiqueta) { this.etiqueta = etiqueta; }
        @Override public String toString() { return etiqueta; }
    }

    public enum TipoTubo {
        RECTO("Recto (1-1/8\")"),
        CONICO("Cónico (Tapered)");

        private final String etiqueta;
        TipoTubo(String etiqueta) { this.etiqueta = etiqueta; }
        @Override public String toString() { return etiqueta; }
    }

    public enum TipoFreno {
        HIDRAULICO("Disco Hidráulico"),
        MECANICO("Disco Mecánico");

        private final String etiqueta;
        TipoFreno(String etiqueta) { this.etiqueta = etiqueta; }
        @Override public String toString() { return etiqueta; }
    }
}