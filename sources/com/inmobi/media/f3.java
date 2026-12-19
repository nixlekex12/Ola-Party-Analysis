package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class f3 {

    @NotNull
    public static final f3 a = null;

    static {
        a = new f3();
    }

    public f3() {
    }

    @NotNull
    public final JSONArray a(@NotNull e3 r4, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "it");
        Intrinsics.checkNotNullParameter(r5, "skipList");
        JSONArray r0 = new JSONArray();
        e3.a r1 = e3.j;
        if (a("ac", r5) == false) goto L6;
        r0.put(r4.a);
    L6:
        if (a("bid", r5) == false) goto L9;
        r0.put(r4.b);
    L9:
        if (a("its", r5) == false) goto L12;
        r0.put(r4.c);
    L12:
        if (a("vtm", r5) == false) goto L15;
        r0.put(r4.d);
    L15:
        if (a("plid", r5) == false) goto L18;
        r0.put(r4.e);
    L18:
        if (a("catid", r5) == false) goto L21;
        r0.put(r4.f);
    L21:
        if (a("hcd", r5) == false) goto L24;
        r0.put(r4.g);
    L24:
        if (a("hsv", r5) == false) goto L27;
        r0.put(r4.h);
    L27:
        if (a("hcv", r5) == false) goto L29;
        r0.put(r4.i);
    L29:
        return r0;
    }

    public final boolean a(@NotNull String r2, @NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "skipList");
        return !r3.contains(r2);
    }
}
