package com.yy.voice.bgpermission;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    private final int a;

    @NotNull
    private final String b;

    @Nullable
    private final String c;

    public e(int r2, @NotNull String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "title");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(e.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.voice.bgpermission.SceneInfo");
        e r6 = (e) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.c, r6.c) == true) goto L21;
        return false;
    L21:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.b.hashCode()) * 31;
        String r1 = this.c;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "(scene=" + this.a + ')';
    }
}
