package enums;

public enum EmailCheckBox {

    OPT_OUT("opt-out"),
    INVALID("invalid");

    private final String title;

    EmailCheckBox(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
