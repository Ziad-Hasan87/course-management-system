public class CourseModule{
    courseComponent arra[];
    int index;
    public CourseModule(int size){
        index = 0;
        arra = new courseComponent[size];
    }
    public void addModule(int type, String name){
        if(type==1) arra[index] = new lesson(name);
        else if(type == 0) arra[index] = new classwork(name);
        index++;
    }
    public void details(){
        for(int i = 0; i < index; i++){
            arra[i].showDetails();
        }
    }
}