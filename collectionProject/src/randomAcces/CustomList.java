package randomAcces;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

class CustomList implements RandomAccess {  
    private List<Integer> data;  
    // Constr  
    public CustomList() {  
        data = new ArrayList<>();  
    }  
    // Method to add an element to the custom list  
    public void add(int element) {  
        data.add(element);  
    }  
    // Method to get an element at a specified index  
    public int get(int index) {  
        return data.get(index);  
    }  
}
