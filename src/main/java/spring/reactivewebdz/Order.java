package spring.reactivewebdz;

import lombok.Data;

import java.util.List;

@Data
public class Order {

    private int id;
    private List<String> items;

}
