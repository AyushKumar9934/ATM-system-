package state;

import entity.Card;
import enums.ATM_STATUS;

public interface ParentState {

    void insertCard(Card card);
    void enterPin(String pin);
    void selectOption(String option);
    void dispenseCash(int amount);
    void ejectCard();


}
