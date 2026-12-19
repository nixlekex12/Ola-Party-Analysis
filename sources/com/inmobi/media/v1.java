package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v1 {

    @NotNull
    public String a;
    public long b;
    public int c;

    @Nullable
    public String d;

    public v1(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "eventType");
        this.a = r2;
        this.d = r3;
        this.b = System.currentTimeMillis();
    }

    @NotNull
    public final String a() {
        String r0 = this.d;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }
}
