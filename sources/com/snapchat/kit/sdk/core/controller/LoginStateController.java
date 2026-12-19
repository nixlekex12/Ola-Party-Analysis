package com.snapchat.kit.sdk.core.controller;

/* JADX INFO: loaded from: classes4.dex */
public interface LoginStateController {

    public interface OnLoginStartListener {
        void onLoginStart();
    }

    public interface OnLoginStateChangedListener {
        void onLoginFailed();

        void onLoginSucceeded();

        void onLogout();
    }

    void addOnLoginStartListener(OnLoginStartListener r1);

    void addOnLoginStateChangedListener(OnLoginStateChangedListener r1);

    void removeOnLoginStartListener(OnLoginStartListener r1);

    void removeOnLoginStateChangedListener(OnLoginStateChangedListener r1);
}
