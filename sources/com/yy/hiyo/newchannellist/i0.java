package com.yy.hiyo.newchannellist;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {
    private final boolean a;
    private final boolean b;

    public i0() {
        boolean r0 = false;
        this(r0, r0, 3, null);
    }

    public i0(boolean r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ i0(boolean r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = false;
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ i0 b(i0 r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.b;
    L9:
        return r0.a(r1, r2);
    }

    @NotNull
    public final i0 a(boolean r2, boolean r3) {
        return new i0(r2, r3);
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean d() {
        return this.a;
    }

    public final boolean e() {
        if (this.a == false) goto L5;
    L8:
        return true;
    L5:
        if (this.b == false) goto L8;
        return false;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i0) == true) goto L8;
        return false;
    L8:
        i0 r6 = (i0) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.b;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return r3 + r1;
    }

    @NotNull
    public String toString() {
        return "V5NearByStatus(hideLocation=" + this.a + ", hasLocationPermission=" + this.b + ')';
    }
}
