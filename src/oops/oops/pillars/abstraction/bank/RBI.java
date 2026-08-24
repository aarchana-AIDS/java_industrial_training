package oops.oops.pillars.abstraction.bank;

abstract class RBI {

    abstract int ROI();

    void welcomemessage() {
        System.out.println("Welcome");
    }

    static void termsAndConditions() {
        System.out.println("Some terms and conditions");
    }
}

class HDFC extends RBI {

    int ROI() {
        return 6;
    }

    void welcomeToHDFC() {
        System.out.println("Welcome to HDFC");
    }
}

class SBI extends RBI {

    int ROI() {
        return 1;
    }

    void welcomeToSBI() {
        System.out.println("Welcome to SBI");
    }
}

class DriveCode {

    public static void main(String[] args) {

        HDFC hdfc = new HDFC();

        System.out.println(hdfc.ROI());
        hdfc.welcomemessage();
        RBI.termsAndConditions();

        SBI sbi = new SBI();

        System.out.println(sbi.ROI());
        sbi.welcomemessage();
        RBI.termsAndConditions();
    }
}