package state;

import entity.Card;
import enums.ATM_STATUS;
import service.ATMService;

public class Authenticated implements  ParentState{
    private  final ATMService atmService;

    public Authenticated(ATMService atmService) {
        this.atmService = atmService;
    }

    @Override
    public void insertCard(Card card) {

    }

    @Override
    public void enterPin(String pin) {


    }

    @Override
    public void selectOption(String option) {
        System.out.println("Option selected: Withdrawal.");
        atmService.setState(new DispenseCash(atmService));

    }

    @Override
    public void dispenseCash(int amount) {

    }

    @Override
    public void ejectCard() {

    }


}
