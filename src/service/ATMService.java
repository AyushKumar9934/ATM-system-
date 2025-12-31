package service;

import entity.ATM;
import entity.Card;
import state.Idlestate;
import state.ParentState;

public class ATMService {
    private  final ATM currATM;

    public void setState(ParentState state) {
        this.state = state;
    }

    public ParentState getState() {
        return state;
    }

    private ParentState state ;

    public Card getCurrCard() {
        return currCard;
    }

    public void setCurrCard(Card currCard) {
        this.currCard = currCard;
    }

    public ATM getCurrATM() {
        return currATM;
    }

    private Card currCard;

    public ATMService(ATM currATM) {
        this.currATM=currATM;
        this.state=new Idlestate(this);

    }

    public  void insertCard(Card card){
        state.insertCard(card);
    }
    public  void enterPin(String pin){
        state.enterPin(pin);
    }
    public void selectOption(String option){
        state.selectOption(option);
    }
    public void dispenseCash(int amount){
        state.dispenseCash(amount);
    }
    public void ejectCard(){
        state.ejectCard();
    }

}
