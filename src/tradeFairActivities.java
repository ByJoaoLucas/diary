import java.util.Objects;

public class tradeFairActivities {
    private String description;
    private double notice;
    private final int tag;

    public tradeFairActivities(int tag, String description, double notice) {
        this.description = description;
        this.notice = notice;
        this.tag = tag;
    }

    public String getDescription() {
        return description;
    }

    public double getNotice() {
        return notice;
    }

    public int getTag() {
        return tag;
    }

    @Override
    public String toString() {
        return  "Tag | " + tag +
                " Atividade de Férias | " +
                " Descrição | " + description +
                " Nota | " + notice;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof tradeFairActivities that)) return false;
        return tag == that.tag;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tag);
    }
}
