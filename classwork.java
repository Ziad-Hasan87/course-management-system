public class classwork implements courseComponent {
    String name;
    public classwork(String n){
        name = n;
    }
    public void showDetails(){
        System.out.println("classwork name: " + name);
    }
}
