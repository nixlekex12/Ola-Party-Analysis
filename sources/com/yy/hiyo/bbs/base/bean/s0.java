package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public s0(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "tid");
        Intrinsics.checkNotNullParameter(r3, "topicId");
        Intrinsics.checkNotNullParameter(r4, "text");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s0) == true) goto L8;
        return false;
    L8:
        s0 r6 = (s0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelfIeTag(tid=" + this.a + ", topicId=" + this.b + ", text=" + this.c + ')';
    }
}
