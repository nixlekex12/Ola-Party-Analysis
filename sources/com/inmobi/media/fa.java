package com.inmobi.media;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class fa {

    @Nullable
    public String a;

    @Nullable
    public byte[] b;

    @Nullable
    public ca c;
    public int d;

    @Nullable
    public Map<String, ? extends List<String>> e;

    public fa() {
    }

    @Nullable
    public final ca a() {
        return this.c;
    }

    public final void a(@Nullable Map<String, ? extends List<String>> r1) {
        this.e = r1;
    }

    public final void a(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        if (r4.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.b = new byte[0];
        return;
    L9:
        byte[] r1 = new byte[r4.length];
        this.b = r1;
        System.arraycopy(r4, 0, r1, 0, r4.length);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final String b() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        String r1 = da.a(this.b);
        this.a = r1;
        return r1;
    L6:
        return r0;
    }

    @NotNull
    public final byte[] c() {
        byte[] r0 = this.b;
        if (r0 == null) goto L13;
        if (r0.length != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L13;
        Intrinsics.e(r0);
        byte[] r1 = new byte[r0.length];
        byte[] r3 = this.b;
        Intrinsics.e(r3);
        System.arraycopy(r3, 0, r1, 0, r3.length);
        return r1;
    L7:
        r2 = false;
    L13:
        return new byte[0];
    }

    public final boolean d() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }
}
