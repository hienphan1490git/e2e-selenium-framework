package models;

import constants.DataFileConstants;
import utils.JsonUtils;

public class CustomerData {
    private Customer defaultCustomer;
    private Customer vipCustomer;

    public Customer getDefaultCustomer() {
        return defaultCustomer;
    }

    public Customer getVipCustomer() {
        return vipCustomer;
    }
}
