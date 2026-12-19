package com.yy.hiyo.channel.module.recommend.ola;

import com.yy.hiyo.channel.module.recommend.base.h;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class OlaTopTab {
    private final int a;

    @NotNull
    private final String b;
    private boolean c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public OlaTopTab(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "title");
        this.a = r2;
        this.b = r3;
        this.d = k.b(new OlaTopTab$mvpContext$2(this));
        this.e = k.b(new OlaTopTab$tabDelegate$2(this));
    }

    public static final /* synthetic */ PageMvpContext a(OlaTopTab r0) {
        return r0.b();
    }

    private final PageMvpContext b() {
        return (PageMvpContext) this.d.getValue();
    }

    @NotNull
    public final h c() {
        return (h) this.e.getValue();
    }

    public final int d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof OlaTopTab) == true) goto L8;
        return false;
    L8:
        OlaTopTab r6 = (OlaTopTab) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final void f(boolean r1) {
        this.c = r1;
        if (r1 == false) goto L5;
        c().z();
        return;
    L5:
        c().A();
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OlaTopTab(tabType=" + this.a + ", title=" + this.b + ')';
    }
}
