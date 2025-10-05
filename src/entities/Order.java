package entities;

import java.util.Date;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Order {
	  private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	  private Date moment;
private OrderStatus status;

private Client client;
private List<OrderItem>item = new ArrayList<>();

public Order() {
	}

public Order(Date moment, OrderStatus status, Client client) {
	this.moment = moment;
	this.status = status;
	this.client = client;
}



public void addItem(OrderItem item) {
	this.item.add(item);
}

public void removeItem(OrderItem item) {
	this.item.remove(item);
}


public double total() {
    double sum = 0.0;
    for (OrderItem it : item) {
        sum += it.subTotal();
    }
    return sum;
}

@Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("ORDER SUMMARY:\n");
    sb.append("Order moment: " + sdf.format(moment) + "\n");
    sb.append("Order status: " + status + "\n");
    sb.append("Client: " + client + "\n");
    sb.append("Order items:\n");
    for (OrderItem item : item) {
        sb.append(item + "\n");
    }
    sb.append("Total price: $" + String.format("%.2f", total()));
    return sb.toString();
}

}




