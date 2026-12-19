package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {
    public Preconditions() {
        throw new AssertionError("Cannot use constructor to make a new instance");
    }

    public static boolean a() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static void checkArgument(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    public static void checkHandlerThread(Handler r1) {
        checkHandlerThread(r1, "Must be called on the handler thread");
    }

    public static void checkHandlerThread(Handler r1, String r2) {
        if (Looper.myLooper() != r1.getLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException(r2);
    }

    public static void checkMainThread(String r1) {
        if (a() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException(r1);
    }

    public static void checkNotMainThread() {
        if (a() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Must not be called on the main application thread");
    }

    public static <O> O checkNotNull(O r1) {
        if (r1 == null) goto L5;
        return r1;
    L5:
        throw new NullPointerException("must not refer to a null object");
    }

    public static <O> O checkNotNull(O r0, Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.valueOf(r1));
    }

    public static void checkState(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r1));
    }
}
