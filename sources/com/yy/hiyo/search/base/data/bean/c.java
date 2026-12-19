package com.yy.hiyo.search.base.data.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    private final String a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final List<String> c;

    public c(@NotNull String r2, @NotNull List<String> r3, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r2, "defaultSearchText");
        Intrinsics.checkNotNullParameter(r3, "configWordList");
        Intrinsics.checkNotNullParameter(r4, "userWordList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<String> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final List<String> c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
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
        return "SearchConfigBean(defaultSearchText=" + this.a + ", configWordList=" + this.b + ", userWordList=" + this.c + ')';
    }
}
