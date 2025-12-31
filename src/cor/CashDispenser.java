package cor;

import entity.Card;

public interface CashDispenser {
    void setNextDispenser(CashDispenser cashDispenser);
    boolean canDispense(int amount);
    void dispanse(int amount);
}
