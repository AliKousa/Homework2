package state;

import model.Order;

public class CancelledState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("[خطأ انتقال] لا يمكن دفع طلب ملغى (Cancelled).");
    }

    @Override
    public void ship(Order order) {
        System.out.println("[خطأ انتقال] لا يمكن شحن طلب ملغى (Cancelled).");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("[خطأ انتقال] لا يمكن تسليم طلب ملغى (Cancelled).");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("[خطأ انتقال] الطلب #" + order.getOrderId() + " ملغى مسبقاً.");
    }

    @Override
    public String getStateName() {
        return "Cancelled";
    }
}