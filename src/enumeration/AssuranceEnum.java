package enumeration;

public enum AssuranceEnum {
    habitat("entity.Assurance Habitation"),
    Auto("entity.Assurance Auto");

    public String label;
    private AssuranceEnum(String label) {
        this.label = label;
    }
}
