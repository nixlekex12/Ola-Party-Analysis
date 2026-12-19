package com.yy.hiyo.relation.friend.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    @Nullable
    private final List<Long> a;
    private final long b;
    private final boolean c;

    @Nullable
    private List<Long> d;
    private final long e;

    public h(@Nullable List<Long> r1, long r2, boolean r4, @Nullable List<Long> r5, long r6) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public final boolean a() {
        return this.c;
    }

    public final long b() {
        return this.e;
    }

    public final long c() {
        return this.b;
    }

    @NotNull
    public final List<Long> d() {
        List<Long> r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList();
    }

    public final void e(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.d = r2;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final List<Long> f() {
        List<Long> r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public int hashCode() {
        List<Long> r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = ((r2 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
        boolean r4 = this.c;
        ?? r5 = r4;
        if (r4 == false) goto L9;
        r5 = 1;
    L9:
        int r6 = (r3 + r5) * 31;
        List<Long> r7 = this.d;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return ((r6 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("(uidList=");
        List<Long> r1 = this.a;
        Integer r2 = null;
        if (r1 == null) goto L5;
        Integer r3 = Integer.valueOf(r1.size());
    L6:
        r0.append(r3);
        r0.append(", version=");
        r0.append(this.b);
        r0.append(", first=");
        r0.append(this.c);
        r0.append(", newFriends=");
        List<Long> r4 = this.d;
        if (r4 == null) goto L9;
        r2 = Integer.valueOf(r4.size());
    L9:
        r0.append(r2);
        r0.append(", timestamp=");
        r0.append(this.e);
        r0.append(')');
        return r0.toString();
    L5:
        r3 = null;
        goto L6
    }
}
