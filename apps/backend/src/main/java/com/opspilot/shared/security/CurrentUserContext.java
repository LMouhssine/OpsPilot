package com.opspilot.shared.security;

public final class CurrentUserContext {

    private static final ThreadLocal<CurrentUser> CURRENT_USER = new ThreadLocal<>();

    private CurrentUserContext() {
    }

    public static void set(CurrentUser currentUser) {
        CURRENT_USER.set(currentUser);
    }

    public static CurrentUser get() {
        CurrentUser currentUser = CURRENT_USER.get();
        if (currentUser == null) {
            throw new IllegalStateException("No current user bound to request");
        }
        return currentUser;
    }

    public static void clear() {
        CURRENT_USER.remove();
    }
}
