package com.joyy.hagorpc;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class s {

    @Nullable
    private final r a;

    @NotNull
    private final byte[] b;
    private final long c;
    private final long d;
    private final long e;

    @Nullable
    private final Map<String, List<String>> f;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@Nullable r r2, @NotNull byte[] r3, long r4, long r6, long r8, @Nullable Map<String, ? extends List<String>> r10) {
        Intrinsics.checkNotNullParameter(r3, "payload");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
        this.f = r10;
    }

    @Nullable
    public final r a() {
        return this.a;
    }

    public final long b() {
        return this.e;
    }

    @NotNull
    public final byte[] c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    public final long e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof s) == true) goto L8;
        return false;
    L8:
        s r9 = (s) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (com.hago.kmmbase.m.a(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final Map<String, List<String>> f() {
        return this.f;
    }

    public int hashCode() {
        r r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = ((((((((r2 * 31) + com.hago.kmmbase.m.b(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        Map<String, List<String>> r4 = this.f;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return r3 + r1;
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "RPCCallResponse(call=" + this.a + ", payloadSize=" + this.b.length + ", resLength=" + this.c + ", resTimestamp=" + this.d + ", dispatchTimestamp=" + this.e + ", responseHeader=" + this.f + ')';
    }
}
