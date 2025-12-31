package state;

import cor.CashDispenser;
import cor.CashDispenserBuilder;
import entity.Card;
import enums.ATM_STATUS;
import service.ATMService;

public class DispenseCash implements  ParentState{
private  final ATMService atmService;

    public DispenseCash(ATMService atmService) {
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

    }

    @Override
    public void dispenseCash(int amount) {
        CashDispenserBuilder builder=new CashDispenserBuilder(atmService);
       CashDispenser cashDispenser= builder.build();
        int atmBalance=atmService.getCurrATM().getAvailablBalanc();
        if(amount>atmBalance){
            System.out.println("insufficient balance in atm");
            ejectCard();
            return;

        }
        if(amount>atmService.getCurrCard().getAccount().getBalance()){
            System.out.println("not sufficient balance in account");
            ejectCard();
            return;
        }
        if(!cashDispenser.canDispense(amount)){
            System.out.println("cant be didected in the availbale nominal");
            ejectCard();
            return;
        }
        int currBalance=atmService.getCurrATM().getAvailablBalanc();
        int currAvailableBalance=atmService.getCurrCard().getAccount().getBalance();
        cashDispenser.dispanse(amount);
        atmService.getCurrATM().setAvailablBalanc(currBalance-amount);
        atmService.getCurrCard().getAccount().setBalance(currAvailableBalance-amount);
        System.out.println("total amount withdraw is "+ amount+ "available "+ atmService.getCurrCard().getAccount().getBalance());
    }

    @Override
    public void ejectCard() {
        atmService.setCurrCard(null);
        System.out.println("card ejected");
        atmService.setState(new Idlestate(atmService));

    }


}
