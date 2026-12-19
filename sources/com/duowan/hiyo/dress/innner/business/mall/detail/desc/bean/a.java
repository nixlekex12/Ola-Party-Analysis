package com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.dyres.inner.d;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.Resource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final int a;
    private final int b;

    @NotNull
    private final d c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    @Nullable
    private final Resource j;

    public a(int r2, int r3, @NotNull d r4, @NotNull String r5, @NotNull String r6, int r7, int r8, int r9, int r10, @Nullable Resource r11) {
        Intrinsics.checkNotNullParameter(r4, "bgResource");
        Intrinsics.checkNotNullParameter(r5, "title");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CONTENT);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    @NotNull
    public final d a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.i;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (this.g == r6.g) goto L30;
        return false;
    L30:
        if (this.h == r6.h) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final int f() {
        return this.b;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.f;
    }

    public int hashCode() {
        int r0 = ((((((((((((((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
        Resource r1 = this.j;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @Nullable
    public final Resource i() {
        return this.j;
    }

    @NotNull
    public final String j() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return "DressProductIntroItem(icon=" + this.a + ", iconSelected=" + this.b + ", bgResource=" + this.c + ", title=" + this.d + ", content=" + this.e + ", mountWidth=" + this.f + ", mountHeight=" + this.g + ", dx=" + this.h + ", dy=" + this.i + ", resources=" + this.j + ')';
    }
}
