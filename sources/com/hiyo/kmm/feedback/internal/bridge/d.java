package com.hiyo.kmm.feedback.internal.bridge;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    private final String a;
    private final boolean b;
    private final long c;
    private final boolean d;

    @NotNull
    private final String e;
    private final long f;

    public d(@NotNull String r2, boolean r3, long r4, boolean r6, @NotNull String r7, long r8) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        Intrinsics.checkNotNullParameter(r7, "fileName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.f;
    }

    public final long d() {
        return this.c;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (((r0 + r3) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r5 = this.d;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return ((((r4 + r2) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f);
    }

    @NotNull
    public String toString() {
        return "FeedbackFileInfo(filePath=" + this.a + ", isExist=" + this.b + ", length=" + this.c + ", isDir=" + this.d + ", fileName=" + this.e + ", lastModified=" + this.f + ')';
    }
}
