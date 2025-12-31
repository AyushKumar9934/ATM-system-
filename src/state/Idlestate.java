package state;

import entity.Card;
import enums.ATM_STATUS;
import service.ATMService;

public class Idlestate implements ParentState {
    private  final ATMService atmService;

    public Idlestate(ATMService atmService) {
        this.atmService=atmService;
    }

    public void insertCard(Card card){
        atmService.setCurrCard(card);
        System.out.println("card inserted");
        atmService.setState(new CardInserted(atmService));

    }

    @Override
    public void enterPin(String pin) {
        System.out.println("card is not inserted ");
    }

    @Override
    public void selectOption(String option) {
        System.out.println("first  enter pin");

    }

    @Override
    public void dispenseCash(int amount) {
        System.out.println("first authenticate");

    }

    @Override
    public void ejectCard() {
        atmService.setState(new Idlestate(atmService));
        System.out.println("card ejected successfully");

    }



}
