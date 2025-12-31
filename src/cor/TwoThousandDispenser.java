package cor;

import service.ATMService;

public class TwoThousandDispenser implements  CashDispenser{
  private  CashDispenser next;
  private  final ATMService atmService;

    public TwoThousandDispenser(ATMService atmService) {
        this.atmService = atmService;
    }


    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next=next;
    }

    @Override
    public boolean canDispense(int amount) {
        int count=atmService.getCurrATM().getTwoThousandNotes();
        int required=Math.min(amount/2000,count);
        int reminder=amount-required*2000;
        return reminder==0 || (next!=null && next.canDispense(reminder));

    }

    @Override
    public void dispanse(int amount) {
        int count=atmService.getCurrATM().getTwoThousandNotes();
        int required=Math.min(amount/2000,count);
        atmService.getCurrATM().setTwoThousandNotes(count-required);
        System.out.println("Dispensed " + required + " x 2000 notes");
        int remainder=amount-required*2000;
        if(remainder>0 && next!=null){
            next.dispanse(remainder);
        }

    }
}
