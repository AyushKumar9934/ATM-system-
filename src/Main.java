import entity.ATM;
import entity.Account;
import entity.Card;
import service.ATMService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
   //creating acount
    Account acc1=new Account("1234",1600);

    //creating ATM
    ATM  atm1=new ATM("atm1",1,1,4);

    //creating service
    ATMService atmService=new ATMService(atm1);

    //creating Card
    Card card=new Card("12345","8185",acc1);

    atmService.insertCard(card);
    atmService.enterPin("8185");
    atmService.selectOption("withdraw");
    atmService.dispenseCash(900);

}
