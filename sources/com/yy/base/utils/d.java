package com.yy.base.utils;

import android.text.format.DateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final HashMap<String, String> b = null;

    static {
        a = new d();
        b = new HashMap();
    }

    private d() {
    }

    private final String c(String r3) {
        HashMap<String, String> r0 = b;
        String r1 = r0.get(r3);
        if (r1 != null) goto L5;
        r1 = DateFormat.getBestDateTimePattern(Locale.getDefault(), r3);
        r0.put(r3, r1);
    L5:
        if (r1 != null) goto L8;
        return r3;
    L8:
        return r1;
    }

    @NotNull
    public final String a(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "format");
        return b(new Date(r2), r4);
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    @NotNull
    public final String b(@Nullable Date r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "format");
        if (r2 != null) goto L11;
        return "";
    L11:
        return DateFormat.format(c(r3), r2).toString();
    L8:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    @NotNull
    public final String d(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "format");
        return b(new Date(r2), r4);
    }

    @NotNull
    public final String e(long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "format");
        return d(r3 * ((long) 1000), r5);
    }
}
