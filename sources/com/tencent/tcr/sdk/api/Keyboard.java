package com.tencent.tcr.sdk.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface Keyboard {
    void checkKeyboardCapsLock(@NonNull AsyncCallback<String> r1);

    void onKeyboard(int r1, boolean r2);

    void onKeyboard(int r1, boolean r2, boolean r3);

    void resetKeyboard();

    void resetKeyboardCapsLock();
}
