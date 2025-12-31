package cor;

import service.ATMService;

public class OneHunderedDispenser implements  CashDispenser {
    private CashDispenser next;
    private final ATMService atmService;

    public OneHunderedDispenser(ATMService atmService) {
        this.atmService = atmService;
    }


    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next = next;
    }

    @Override
    public boolean canDispense(int amount) {
        int count = atmService.getCurrATM().getOneHundredNotes();
        int required = Math.min(amount / 100, count);
        int reminder = amount - required * 100;
        return reminder == 0 || (next != null && next.canDispense(reminder));

    }

    @Override
    public void dispanse(int amount) {
        int count = atmService.getCurrATM().getOneHundredNotes();
        int required = Math.min(amount / 100, count);
        atmService.getCurrATM().setOneHundredNotes(count - required);
        System.out.println("Dispensed " + required + " x 100 notes");
        int remainder = amount - required * 100;
        if (remainder > 0 && next != null) {
            next.dispanse(remainder);
        }
    }
}
