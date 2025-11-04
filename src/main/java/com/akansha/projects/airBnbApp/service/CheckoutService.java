package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);
}
