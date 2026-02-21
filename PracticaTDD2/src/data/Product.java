package data;

import org.junit.platform.commons.util.StringUtils;

public final class Product {

	private final String description;

	private final Double basePrice;

	private final Integer vat;

	public Product(String description, Double basePrice, Integer vat) throws IllegalArgumentException {

		fieldsValidator(description, basePrice, vat);
		this.description = description;
		this.basePrice = basePrice;
		this.vat = vat;
	}


	public String getDescription() {
		return description;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public double getVat() {
		return vat;
	}

	@Override
	public String toString() {
		return "Product \"" + description + "\"";
	}

	private void fieldsValidator(String description, Double basePrice, Integer vat) {
		if (StringUtils.isBlank(description) || basePrice == null || basePrice < 0 || vat == null) {

			throw new IllegalArgumentException();
		}
	}

}
