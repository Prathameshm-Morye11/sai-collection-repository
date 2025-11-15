package com.demo.application.service;

import java.util.Map;

import com.demo.application.entity.Otp;

public interface OtpService {

	public Otp createOtp(Otp otp);

	public Otp findOtp(String username);

	public Otp updateOtp(String otpId, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Otp findOtpByUserId(String username, int otp);
}
