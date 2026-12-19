package com.yy.base.sword;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @NotNull
    private final WeakReference<Thread> a;
    private final int b;
    private int c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final String f;
    private final boolean g;
    private final boolean h;

    @NotNull
    private final String i;

    @NotNull
    public final WeakReference<Thread> a() {
        return this.a;
    }

    public final boolean b() {
        return this.g;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof i) == true) goto L8;
        return false;
    L8:
        i r9 = (i) r8;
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
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f.hashCode()) * 31;
        boolean r1 = this.g;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.h;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return ((r4 + r2) * 31) + this.i.hashCode();
    }

    @NotNull
    public String toString() {
        if (this.a.get() == null) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("ThreadLog:instance:");
        r0.append(this.b);
        r0.append(", ref:");
        r0.append(this.a.get());
        String r7 = ", executedCount:";
    L6:
        r0.append(r7);
        r0.append(this.c);
        r0.append(", threadName:");
        r0.append(this.d);
        r0.append(", threadId:");
        r0.append(this.e);
        r0.append(", tag:");
        r0.append(this.f);
        r0.append(", useProxy:");
        r0.append(this.g);
        r0.append(", isUnknownThread:");
        r0.append(this.h);
        r0.append(", className: ");
        r0.append(this.i);
        return r0.toString();
    L5:
        r0 = new StringBuilder();
        r0.append("ThreadLog:instance:");
        r0.append(this.b);
        r7 = ", ref:gc release, executedCount:";
        goto L6
    }
}
