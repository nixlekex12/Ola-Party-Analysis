package com.yy.hiyo.videorecord.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private String c;
    private float d;
    private float e;

    public b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "sourPath");
        Intrinsics.checkNotNullParameter(r3, "targetPath");
        this.a = r2;
        this.b = r3;
        this.c = "";
        this.d = 0.5f;
        this.e = 0.5f;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final float b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final float e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateExporterConfig(sourPath=" + this.a + ", targetPath=" + this.b + ')';
    }
}
