package cor;

import service.ATMService;

public class CashDispenserBuilder {
    private final ATMService atmService;

    public CashDispenserBuilder(ATMService atmService) {
        this.atmService = atmService;
    }

    public  CashDispenser build(){
        OneHunderedDispenser oneHunderedDispenser=new OneHunderedDispenser(atmService);
        TwoThousandDispenser twoThousandDispenser= new TwoThousandDispenser(atmService);
        FiveHunderedDispenser fiveHunderedDispenser=new FiveHunderedDispenser(atmService);
        twoThousandDispenser.setNextDispenser(fiveHunderedDispenser);
        fiveHunderedDispenser.setNextDispenser(oneHunderedDispenser);
                return twoThousandDispenser;
    }
}
