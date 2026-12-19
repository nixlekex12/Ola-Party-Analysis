package com.joyy.hagorpc;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d0 {

    @NotNull
    private final RPCPacketV2 a;

    @NotNull
    private final byte[] b;
    private final long c;
    private final long d;
    private final long e;

    @Nullable
    private final Map<String, List<String>> f;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(@NotNull RPCPacketV2 r2, @NotNull byte[] r3, long r4, long r6, long r8, @Nullable Map<String, ? extends List<String>> r10) {
        Intrinsics.checkNotNullParameter(r2, "protocol");
        Intrinsics.checkNotNullParameter(r3, "responseData");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
        this.f = r10;
    }

    public /* synthetic */ d0(RPCPacketV2 r13, byte[] r14, long r15, long r17, long r19, Map r21, int r22, DefaultConstructorMarker r23) {
        if ((r22 & 4) == 0) goto L5;
        long r5 = 0;
    L7:
        if ((r22 & 8) == 0) goto L9;
        long r7 = com.hago.kmmbase.c.a.a();
    L11:
        if ((r22 & 16) == 0) goto L13;
        long r9 = com.hago.kmmbase.c.a.a();
    L15:
        if ((r22 & 32) == 0) goto L17;
        Map r11 = null;
    L18:
        this(r13, r14, r5, r7, r9, r11);
        return;
    L17:
        r11 = r21;
        goto L18
    L13:
        r9 = r19;
        goto L15
    L9:
        r7 = r17;
        goto L11
    L5:
        r5 = r15;
        goto L7
    }

    public final long a() {
        return this.e;
    }

    @NotNull
    public final RPCPacketV2 b() {
        return this.a;
    }

    @NotNull
    public final byte[] c() {
        return this.b;
    }

    @Nullable
    public final Map<String, List<String>> d() {
        return this.f;
    }

    public final long e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d0) == true) goto L8;
        return false;
    L8:
        d0 r9 = (d0) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.c == r9.c) goto L15;
        return false;
    L15:
        if (this.d == r9.d) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f, r9.f) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final long f() {
        return this.d;
    }

    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
        Map<String, List<String>> r1 = this.f;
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
        return "ResponseBundle(protocol=" + this.a + ", responseData=" + Arrays.toString(this.b) + ", responseLength=" + this.c + ", responseTimestamp=" + this.d + ", dispatchTimestamp=" + this.e + ", responseHeader=" + this.f + ')';
    }
}
