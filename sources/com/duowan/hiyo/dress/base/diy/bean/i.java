package com.duowan.hiyo.dress.base.diy.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public i(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "picUrl");
        Intrinsics.checkNotNullParameter(r3, "gameUrl");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiyUploadUrlInfo(picUrl=" + this.a + ", gameUrl=" + this.b + ')';
    }
}
