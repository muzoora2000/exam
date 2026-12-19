class YouthBeneficiary {
    protected String beneficiaryId;
    protected String fullName;
    protected String district;

    public YouthBeneficiary(String beneficiaryId, String fullName, String district) {
        this.beneficiaryId = beneficiaryId;
        this.fullName = fullName;
        this.district = district;
    }

    public double calculateStipend() {
        return 50000;
    }

    public String toString() {
        return beneficiaryId + " | " + fullName + " | " + district;
    }
}

class SoftwareDevYouth extends YouthBeneficiary {
    private String githubRepo;
    private int deployedApps;

    public SoftwareDevYouth(String beneficiaryId, String fullName, String district,
                            String githubRepo, int deployedApps) {
        super(beneficiaryId, fullName, district);
        this.githubRepo = githubRepo;
        this.deployedApps = deployedApps;
    }

    @Override
    public double calculateStipend() {
        return super.calculateStipend() + (deployedApps * 10000);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + githubRepo + " | apps=" + deployedApps;
    }
}

public class YouthDemo {
    public static void main(String[] args) {
        SoftwareDevYouth s = new SoftwareDevYouth("SD-014", "Mugisha Brian", "Mbarara",
                "github.com/mugisha/agro-app", 2);
        System.out.println(s);
        System.out.println("Stipend: UGX " + s.calculateStipend());
    }
}
