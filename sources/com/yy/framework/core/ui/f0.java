package com.yy.framework.core.ui;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes5.dex */
final class f0 {
    public static InputMethodManager a(Context r1) {
        return (InputMethodManager) b(r1, "input_method");
    }

    private static Object b(Context r0, String r1) {
        return r0.getSystemService(r1);
    }
}
