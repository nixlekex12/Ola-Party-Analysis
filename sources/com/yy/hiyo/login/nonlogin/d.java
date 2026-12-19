package com.yy.hiyo.login.nonlogin;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class d {

    @NotNull
    private final String a;

    @Nullable
    private final String b;

    @Nullable
    private final Long c;

    public d(@NotNull String r2, @Nullable String r3, @Nullable Long r4) {
        Intrinsics.checkNotNullParameter(r2, "hdid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final HashMap<String, String> a() {
        HashMap<String, String> r0 = new HashMap();
        r0.put("hdid", this.a);
        String r1 = this.b;
        if (r1 == null) goto L5;
        r0.put("deeplink", r1);
    L5:
        Long r2 = this.c;
        if (r2 == null) goto L8;
        r0.put("uid", r2.toString());
    L8:
        return r0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Long r5 = this.c;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ReportParam(hdid=" + this.a + ", deeplink=" + this.b + ", uid=" + this.c + ')';
    }
}
