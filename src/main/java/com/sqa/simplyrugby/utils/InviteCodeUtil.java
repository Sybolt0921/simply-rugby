package com.sqa.simplyrugby.utils;

import com.sqa.simplyrugby.enums.UserRole;

import java.util.HashMap;
import java.util.Map;

public class InviteCodeUtil {

    private static final Map<String, String> INVITE_ROLE_MAP = new HashMap<>();

    static {
        INVITE_ROLE_MAP.put("SRUCOA666", UserRole.COACH.name());
        INVITE_ROLE_MAP.put("SRUJUN222", UserRole.JUNIOR_PLAYER.name());
        INVITE_ROLE_MAP.put("SRUSEN333", UserRole.SENIOR_PLAYER.name());
        INVITE_ROLE_MAP.put("SRUSEC777", UserRole.SECRETARY.name());
        INVITE_ROLE_MAP.put("SRUCHA444", UserRole.CHAIRMAN.name());
        INVITE_ROLE_MAP.put("SRUFIX555", UserRole.FIXTURE_SECRETARY.name());
    }

    public static String getRoleCodeByInviteCode(String inviteCode) {
        if (inviteCode == null) {
            return null;
        }
        return INVITE_ROLE_MAP.get(inviteCode.trim().toUpperCase());
    }

    public static boolean isValid(String inviteCode) {
        return getRoleCodeByInviteCode(inviteCode) != null;
    }
}