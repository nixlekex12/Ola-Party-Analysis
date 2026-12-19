package com.yy.hiyo.channel.plugins.multivideo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final long a;
    private final int b;
    private final boolean c;

    public d(long r1, int r3, boolean r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ d(long r2, int r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = false;
    L8:
        this(r2, r4, r5);
    }

    public static /* synthetic */ d b(d r0, long r1, int r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = r0.b;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r4 = r0.c;
    L12:
        return r0.a(r1, r3, r4);
    }

    @NotNull
    public final d a(long r2, int r4, boolean r5) {
        return new d(r2, r4, r5);
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }

    public final long e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31;
        boolean r1 = this.c;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "MultiVideoAudioSeat(uid=" + this.a + ", micStatus=" + this.b + ", speaking=" + this.c + ')';
    }
}
