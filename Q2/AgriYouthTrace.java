class Beneficiary {
    String role = "Youth";

    Beneficiary() {
        System.out.println("1:Base");
    }
}

class AgriYouth extends Beneficiary {
    String role = "Agripreneur";

    AgriYouth() {
        System.out.println("2:" + super.role + "->" + this.role);
    }
}

public class AgriYouthTrace {
    public static void main(String[] args) {
        new AgriYouth();
    }
}
