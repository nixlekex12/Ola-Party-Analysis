package com.duowan.hiyo.virtualmall.resource;

import java.util.Locale;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    @NotNull
    public static final String a(@NotNull Map<String, String> r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "default");
        String r0 = r5.get(Locale.getDefault().getLanguage());
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        r0 = r5.get("en");
    L11:
        if (r0 != null) goto L13;
    L16:
        boolean r4 = true;
    L18:
        if (r4 == false) goto L20;
        r0 = r5.get("EN");
    L20:
        if (r0 != null) goto L22;
    L23:
        r1 = true;
    L24:
        if (r1 == false) goto L26;
        r0 = r5.get("EN");
    L26:
        if (r0 != null) goto L32;
        String r7 = (String) r.i0(r5.values());
        if (r7 != null) goto L33;
        return r6;
    L33:
        return r7;
    L32:
        return r0;
    L22:
        if (r0.length() != 0) goto L24;
    L13:
        if (r0.length() == 0) goto L16;
        r4 = false;
        goto L18
    L5:
        if (r0.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    public static /* synthetic */ String b(Map r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = "";
    L6:
        return a(r0, r1);
    }
}
