package entitie;

import java.time.LocalDateTime;

import entities.enums.OrderStatus;

public class Order {

    private Integer id;
    private LocalDateTime localDateTime;
    private OrderStatus status;

    public Order(){

    }

    public Order(Integer id, LocalDateTime localDateTime, OrderStatus status){
        this.id = id;
        this.localDateTime = localDateTime;
        this.status = status;
    }

    public Integer getId(){
        return id;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public LocalDateTime getLocalDateTime(){
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime){
        this.localDateTime = localDateTime;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String toString(){
        return "ID NUMBER : "+getId()+"\n"+
        "DATE AND TIME : "+getLocalDateTime()+"\n"+
        "STATUS : "+getStatus()+"\n";
    }


}
