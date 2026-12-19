package com.joyy.hagorpc.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class n0 implements com.joyy.hagorpc.p {

    @NotNull
    private final String a;

    @Nullable
    private final Long b;
    private final boolean c;

    public n0(@NotNull String r2, @Nullable Long r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // com.joyy.hagorpc.p
    public boolean a(@NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "service");
        if (this.c == false) goto L15;
        if (Intrinsics.c(this.a, r6) == false) goto L24;
        Long r8 = this.b;
        if (r8 == null) goto L26;
        if (r8 == null) goto L24;
        if (r8.longValue() != r7) goto L24;
        return true;
    L26:
        return true;
    L24:
        return false;
    L15:
        if (kotlin.text.h.U(r6, this.a, false, 2, null) == false) goto L24;
        Long r9 = this.b;
        if (r9 == null) goto L28;
        if (r9 == null) goto L24;
        if (r9.longValue() != r7) goto L24;
        return true;
    L28:
        return true;
    }

    public final boolean b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @Nullable
    public final Long d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof n0) == true) goto L8;
        return false;
    L8:
        n0 r6 = (n0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Long r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.c);
    L5:
        r2 = 0;
        goto L7
    }
}
