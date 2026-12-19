package com.bumptech.glide.request;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class i extends a<i> {

    @Nullable
    private static i B;

    @Nullable
    private static i C;

    public i() {
    }

    @NonNull
    @CheckResult
    public static i r0(@NonNull Class<?> r1) {
        return new i().g(r1);
    }

    @NonNull
    @CheckResult
    public static i s0(@NonNull com.bumptech.glide.load.engine.h r1) {
        return new i().h(r1);
    }

    @NonNull
    @CheckResult
    public static i t0(@NonNull com.bumptech.glide.load.c r1) {
        return new i().i0(r1);
    }

    @NonNull
    @CheckResult
    public static i u0(boolean r1) {
        if (r1 == false) goto L9;
        if (B != null) goto L7;
        B = new i().k0(true).c();
    L7:
        return B;
    L9:
        if (C != null) goto L12;
        C = new i().k0(false).c();
    L12:
        return C;
    }
}
