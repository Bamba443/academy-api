package sn.supdeco.academieapi.dto;

public record LoginResponse(String accessToken, String tokenType, long expiresInSeconds) {
}
