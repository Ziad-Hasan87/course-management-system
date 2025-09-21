public class lesson implements courseComponent {
    String name;
    
    public lesson(String n){
        name = n;
    }
    public void showDetails(){
        System.out.println("Lesson name: " + name);
    }
}
