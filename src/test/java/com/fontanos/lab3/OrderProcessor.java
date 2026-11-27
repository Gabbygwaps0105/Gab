package com.fontanos.lab3;

import java.util.ArrayList;
import java.util.List;

// Legacy code (2015). No tests. The original developer has left the company.
public class OrderProcessor {

    public List<String> log = new ArrayList<>();

    public double computeTotal(String customerType, double[] prices, int[] qty,
                               String city, String province, String zip) {
        double t = 0;
        for (int i = 0; i < prices.length; i++) {
            t = t + prices[i] * qty[i];
        }
        double d = 0;
        switch (customerType) {
            case "REGULAR": d = 0; break;
            case "MEMBER":  d = t * 0.05; break;
            case "VIP":     d = t * 0.10; break;
            default:        d = 0;
        }
        t = t - d;
        double s;
        if (city.equals("Manila") || city.equals("Makati")) {
            s = 50;
        } else {
            s = 150;
        }
        if (t >= 1000) s = 0;
        t = t + s;
        t = Math.round(t * 100) / 100.0;
        log.add(customerType + "," + city + "," + province + "," + zip + "," + t);
        return t;
    }

    public double computeRefund(String customerType, double[] prices, int[] qty) {
        double t = 0;
        for (int i = 0; i < prices.length; i++) {
            t = t + prices[i] * qty[i];
        }
        double d = 0;
        switch (customerType) {
            case "REGULAR": d = 0; break;
            case "MEMBER":  d = t * 0.05; break;
            case "VIP":     d = t * 0.10; break;
        }
        return Math.round((t - d) * 100) / 100.0;
    }

    // for future use
    public String exportToXml(String format, boolean pretty, int version) {
        return null;
    }
}
