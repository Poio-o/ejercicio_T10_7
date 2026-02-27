
public class Moneda {
    private final String[] values = { "1 céntimo", "2 céntimos", "5 céntimos", "10 cémntimos", "25 céntimos",
            "50 céntimos", "1 euro", "2 euros" };

    private final String[] positions = { "Cara", "Cruz" };

    protected String value = values[(int) (Math.random() * 8)];
    protected String position = positions[(int) (Math.random() * 2)];

    public String getPosition() {
        return position;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format(("%s - %s"), position, value);
    }

}
