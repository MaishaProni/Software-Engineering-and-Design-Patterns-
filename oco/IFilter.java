import java.util.ArrayList;
public interface IFilter<T>{

    ArrayList<T> filter(ArrayList<T> items, Ispecification<T> criteria);
    
}
