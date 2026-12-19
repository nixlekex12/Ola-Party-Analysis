package com.inmobi.media;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class lf {

    @NotNull
    public static final lf a = null;

    static {
        a = new lf();
    }

    public lf() {
    }

    public final long a(byte r5) {
        return ((long) r5) & 255;
    }

    public final long a(String r9) {
        Object[] r10 = new Regex(Intrinsics.o("\\", ":")).split(r9, 0).toArray(new String[0]);
        if (r10 == null) goto L15;
        String[] r11 = (String[]) r10;
        byte[] r1 = new byte[6];
        int r2 = 0;
    L5:
        int r3 = r2 + 1;
        r1[r2] = (byte) Integer.parseInt(r11[r2], CharsKt.checkRadix(16));     // Catch: NumberFormatException -> L12
        if (r3 > 5) goto L9;
        r2 = r3;
        goto L5
    L9:
        long r4 = (((a(r1[5]) | (a(r1[4]) << 8)) | (a(r1[3]) << 16)) | (a(r1[2]) << 24)) | (a(r1[1]) << 32);
        return (a(r1[0]) << 40) | r4;
    L12:
        return 0;
    L15:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final boolean a() {
        if (vc.q() == true) goto L5;
        return false;
    L5:
        boolean r0 = cb.a(vc.d(), "android.permission.ACCESS_WIFI_STATE");
        if (Build.VERSION.SDK_INT < 29) goto L13;
        boolean r2 = cb.a(vc.d(), "android.permission.ACCESS_FINE_LOCATION");
        if (r0 == false) goto L14;
        if (r2 == false) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    L13:
        return r0;
    }

    public final boolean a(int r3) {
        if ((r3 & 2) != 2) goto L5;
        boolean r4 = true;
    L7:
        return !r4;
    L5:
        r4 = false;
        goto L7
    }

    public final boolean a(boolean r4, String r5) {
        if (r4 == false) goto L9;
        if (r5 != null) goto L6;
        return false;
    L6:
        if (kotlin.text.h.y(r5, "_nomap", false, 2, null) == false) goto L11;
        return true;
    L11:
        return false;
    L9:
        return false;
    }
}
