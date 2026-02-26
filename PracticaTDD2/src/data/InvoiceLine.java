
package data;

public final class InvoiceLine {

	private final String productDescription;

	private final double basePrice;

	private final double appliedVat;

	private final double totalPrice;

	private final int units;

	public InvoiceLine(Product product, int units) {
		productValidator(product);
		unitsValidator(units);
		this.productDescription = product.getDescription();
		this.basePrice = product.getBasePrice();
		this.appliedVat = product.getVat();
		this.units = units;
		this.totalPrice = calculateTotalPrice();
	}



	private double calculateTotalPrice() {
		return basePrice * (1 + appliedVat / 100) * this.units;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public double getAppliedVat() {
		return appliedVat;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	private void productValidator(Product product) {
		if (product == null) {
			throw new IllegalArgumentException("product cannot be null");
		}
	}

	private void unitsValidator(int units) {
		if (units <= 0) {
			throw new IllegalArgumentException("minimun units of product is 1 (one)");
		}
	}


}
