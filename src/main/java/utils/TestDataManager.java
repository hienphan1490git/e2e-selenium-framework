package utils;

import constants.DataFileConstants;
import models.Customer;
import models.CustomerData;
import models.ProductData;
import models.TestData;

public class TestDataManager {
    public static TestData getUserData() {
        return JsonUtils.readJson(DataFileConstants.USERS, TestData.class);
    }

    public static ProductData getProductData() {
        return JsonUtils.readJson(DataFileConstants.PRODUCTS, ProductData.class);
    }

    public static CustomerData getCustomerData() {
        return JsonUtils.readJson(DataFileConstants.CUSTOMERS, CustomerData.class);
    }
}
