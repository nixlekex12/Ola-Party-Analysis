package com.duowan.sword.plugin.file.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g {

    @NotNull
    private String a;
    private long b;
    private int c;

    public g() {
        this(null, 0, 0, 7, null);
    }

    public g(@NotNull String r2, long r3, int r5) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    public /* synthetic */ g(String r1, long r2, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = "root";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = 0;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 0;
    L11:
        this(r1, r2, r4);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final void d(long r1) {
        this.b = r1;
    }

    public final void e(int r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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

    public int hashCode() {
        return (((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "LiteFileInfo(dir=" + this.a + ", fileSize=" + this.b + ", subFileNum=" + this.c + ")";
    }
}
