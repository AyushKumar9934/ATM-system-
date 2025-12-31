package entity;

import enums.ATM_STATUS;

public class ATM {
    private  String id;
    int twoThousandNotes;
    int FiveHundredNotes;
    int OneHundredNotes;
    int availablBalanc;


    public ATM(String id, int twoThousandNotes, int fiveHundredNotes, int oneHundredNotes) {
        this.id = id;
        this.twoThousandNotes = twoThousandNotes;
        FiveHundredNotes = fiveHundredNotes;
        OneHundredNotes = oneHundredNotes;
        this.availablBalanc=2000*twoThousandNotes+500*fiveHundredNotes+100*oneHundredNotes;

    }

    public int getTwoThousandNotes() {
        return twoThousandNotes;
    }

    public void setTwoThousandNotes(int twoThousandNotes) {
        this.twoThousandNotes = twoThousandNotes;
    }

    public int getFiveHundredNotes() {
        return FiveHundredNotes;
    }

    public void setFiveHundredNotes(int fiveHundredNotes) {
        FiveHundredNotes = fiveHundredNotes;
    }

    public int getOneHundredNotes() {
        return OneHundredNotes;
    }

    public void setOneHundredNotes(int oneHundredNotes) {
        OneHundredNotes = oneHundredNotes;
    }

    public int getAvailablBalanc() {
        return availablBalanc;
    }

    public void setAvailablBalanc(int availablBalanc) {
        this.availablBalanc = availablBalanc;
    }
}
