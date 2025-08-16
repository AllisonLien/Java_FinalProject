package Exercise;

public class TotalCaloriesScreen extends WorkoutScreen {
    @Override
    public void show() {
        System.out.println("");
        System.out.println("TotalCaloriesScreen: ");
        System.out.println("");

        this.renderOptions();
        this.enterOption();
        this.handleOption();
        this.renderTotalCalories();

        this.setDefaultSettings();
        this.show();
    }
}
