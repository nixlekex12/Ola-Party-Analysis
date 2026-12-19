package com.yy.appbase.recommend.bean;

import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private final long a;

    @NotNull
    private String b;
    private int c;

    @Nullable
    private List<c> d;

    @Nullable
    private Page e;

    @NotNull
    private String f;

    public j(long r1) {
        this.a = r1;
        this.b = "";
        this.f = "";
    }

    public final int a() {
        return this.c;
    }

    @Nullable
    public final List<c> b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    public final long d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L9;
        return false;
    L9:
        if (this.a == ((j) r8).a) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final Page f() {
        return this.e;
    }

    public final void g(int r1) {
        this.c = r1;
    }

    public final void h(@Nullable List<c> r1) {
        this.d = r1;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void k(@Nullable Page r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "GroupChatTab(id=" + this.a + ')';
    }
}
