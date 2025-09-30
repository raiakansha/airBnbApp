package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.entity.Booking;
import com.stripe.exception.StripeException;

public interface ICheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);
}
