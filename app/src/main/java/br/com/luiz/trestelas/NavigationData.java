package br.com.luiz.trestelas;

/** Chaves compartilhadas dos extras; evita divergências entre envio e leitura. */
public final class NavigationData {
    public static final String NAME = "br.com.luiz.trestelas.NAME";
    public static final String CITY = "br.com.luiz.trestelas.CITY";
    public static final String COLOR = "br.com.luiz.trestelas.COLOR";
    public static final String COLOR_RESPONSE = "br.com.luiz.trestelas.COLOR_RESPONSE";

    private NavigationData() { }

    public static String safe(String value) {
        return value == null ? "" : value;
    }
}
