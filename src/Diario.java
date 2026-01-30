import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Diario {
    private List<tradeFairActivities> activities;
    private int nextTag;

    public Diario() {
        this.activities = new ArrayList<>();
        this.nextTag = 1;
    }


    //  adicionar uma nova atividade

    public void addActivity(String description, double notice) {
        tradeFairActivities newActivity = new tradeFairActivities(nextTag,description,notice);
        activities.add(newActivity);
        nextTag++;
        System.out.println("Anotação " + newActivity.getDescription() + " adicionada");
    }

    // listar todas as atividades cadastradas

    public boolean listOfActivities() {
        if(activities.isEmpty()) {
            System.out.println("Diário Vazio");
            return false;
        } else {
            for(tradeFairActivities activity : activities) {
                System.out.println(activity.toString());
            }
        }
        return true;
    }

    // listar as atividades ordenadas pela nota

    public List<tradeFairActivities> listOrderedByGrade() {
        return activities.stream()
                .sorted(Comparator.comparingDouble(tradeFairActivities::getNotice).reversed())
                .collect(Collectors.toList());
    }

    // pesquisar atividades a partir de uma tag

    public boolean searchByTag(int searchTag) {
        for(tradeFairActivities activity : activities) {
            if(activity.getTag() == searchTag) {
                System.out.println(activity.toString());
                return true;
            }
        }
        System.out.println("Não há Atividade com essa Tag!");
        return false;
    }

    // lista vazia

    public boolean isEmpty() {
        return activities.isEmpty();
    }

}
