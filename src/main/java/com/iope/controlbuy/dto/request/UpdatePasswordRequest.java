package com.iope.controlbuy.dto.request;

public record UpdatePasswordRequest(String code,
                                    String email,
                                    String newPassword) {
}
