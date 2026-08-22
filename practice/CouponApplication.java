package practice;

class Coupon {
    private String code;
    private double discountPercent;
    private double minimumAmount;

    public Coupon(String code, double discountPercent, double minimumAmount) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.minimumAmount = minimumAmount;
    }

    public String getCode() {
        return code;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public double getMinimumAmount() {
        return minimumAmount;
    }
}

class CouponValidator {

    public boolean validateCode(String code) {
        return code != null && !code.trim().isEmpty();
    }

    public boolean validateDiscount(double discountPercent) {
        return discountPercent > 0 && discountPercent <= 100;
    }

    public boolean validateMinimumAmount(double minimumAmount) {
        return minimumAmount >= 0;
    }

    public boolean isValid(Coupon coupon) {
        if (coupon == null)
            return false;

        return validateCode(coupon.getCode()) && validateDiscount(coupon.getDiscountPercent())
                && validateMinimumAmount(coupon.getMinimumAmount());

    }
}

class PricingService {
    private CouponValidator validator;

    public PricingService(CouponValidator validator) {
        this.validator = validator;
    }

    public double applyCoupon(Coupon coupon, double cartAmount) {
        if (cartAmount <= 0)
            return cartAmount;

        boolean isValid = validator.isValid(coupon);

        if (!isValid)
            return cartAmount;

        if (cartAmount < coupon.getMinimumAmount())
            return cartAmount;

        return calculateDiscount(cartAmount, coupon.getDiscountPercent());
    }

    public double calculateDiscount(double cartAmount, double discountPercent) {
        double discount = (cartAmount * discountPercent) / 100;
        return cartAmount - discount;
    }
}

public class CouponApplication {
    public static void main(String[] args) {
        CouponValidator validator = new CouponValidator();

        PricingService service = new PricingService(validator);

        Coupon c1 = new Coupon("SAVE10", 10, 500);
        Coupon c2 = new Coupon("", 20, 400);

        double res1 = service.applyCoupon(c1, 1000);
        double res2 = service.applyCoupon(c2, 1000);
        double res3 = service.applyCoupon(c1, 200);

        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);
    }
}
