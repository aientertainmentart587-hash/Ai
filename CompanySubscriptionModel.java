import java.util.List;

public class CompanySubscriptionModel {
    private String companyName;
    private List<SubscriptionPlan> subscriptionPlans;

    public CompanySubscriptionModel(String companyName, List<SubscriptionPlan> subscriptionPlans) {
        this.companyName = companyName;
        this.subscriptionPlans = subscriptionPlans;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public List<SubscriptionPlan> getSubscriptionPlans() {
        return subscriptionPlans;
    }

    public void setSubscriptionPlans(List<SubscriptionPlan> subscriptionPlans) {
        this.subscriptionPlans = subscriptionPlans;
    }

    public static class SubscriptionPlan {
        private String planName;
        private int tier;
        private double price;

        public SubscriptionPlan(String planName, int tier, double price) {
            this.planName = planName;
            this.tier = tier;
            this.price = price;
        }

        public String getPlanName() {
            return planName;
        }

        public void setPlanName(String planName) {
            this.planName = planName;
        }

        public int getTier() {
            return tier;
        }

        public void setTier(int tier) {
            this.tier = tier;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }
}