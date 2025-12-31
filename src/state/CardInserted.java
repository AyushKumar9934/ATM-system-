package state;

import entity.Card;
import enums.ATM_STATUS;
import service.ATMService;

public class CardInserted implements  ParentState{
    private final ATMService atmService;

    public CardInserted(ATMService atmService) {
        this.atmService = atmService;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("already card is inserted");

    }

    @Override
    public void enterPin(String pin) {
        if(atmService.getCurrCard().getPin()==pin){
            System.out.println("authenticated successfully");
            atmService.setState(new Authenticated(this.atmService));
        }
        System.out.println("wrong pin ");
    }

    @Override
    public void selectOption(String option) {

    }

    @Override
    public void dispenseCash(int amount) {

    }

    @Override
    public void ejectCard() {

    }


}
