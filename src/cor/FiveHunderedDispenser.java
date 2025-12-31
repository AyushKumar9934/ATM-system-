package cor;

import service.ATMService;

public class FiveHunderedDispenser implements CashDispenser {
    private  CashDispenser next;
    private  final ATMService atmService;

    public FiveHunderedDispenser(ATMService atmService) {
        this.atmService = atmService;
    }

    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next=next;
    }

    @Override
    public boolean canDispense(int amount) {
        int count=atmService.getCurrATM().getFiveHundredNotes();
        int required=Math.min(amount/500,count);
        int reminder=amount-required*500;
        return reminder==0 || (next!=null && next.canDispense(reminder));

    }

    @Override
    public void dispanse(int amount) {
        int count=atmService.getCurrATM().getFiveHundredNotes();
        int required=Math.min(amount/500,count);
        atmService.getCurrATM().setFiveHundredNotes(count-required);
        System.out.println("Dispensed " + required + " x 500 notes");
        int remainder=amount-required*500;
        if(remainder>0 && next!=null){
            next.dispanse(remainder);
        }

    }
}
