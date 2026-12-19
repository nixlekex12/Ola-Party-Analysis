package com.yy.hiyo.login.changebind;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    @NotNull
    private final ChangedBindAccount.PayPlatform a;

    @NotNull
    private final String b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @NotNull
    private final String g;

    public y(@NotNull ChangedBindAccount.PayPlatform r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r2, "platform");
        Intrinsics.checkNotNullParameter(r3, "orderId");
        Intrinsics.checkNotNullParameter(r4, "imageA");
        Intrinsics.checkNotNullParameter(r5, "imageAUrl");
        Intrinsics.checkNotNullParameter(r6, "imageB");
        Intrinsics.checkNotNullParameter(r7, "imageBUrl");
        Intrinsics.checkNotNullParameter(r8, "remark");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    public /* synthetic */ y(ChangedBindAccount.PayPlatform r11, String r12, String r13, String r14, String r15, String r16, String r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 8) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r18 & 16) == 0) goto L9;
        String r7 = "";
    L11:
        if ((r18 & 32) == 0) goto L13;
        String r8 = "";
    L15:
        if ((r18 & 64) == 0) goto L17;
        String r9 = "";
    L18:
        this(r11, r12, r13, r6, r7, r8, r9);
        return;
    L17:
        r9 = r17;
        goto L18
    L13:
        r8 = r16;
        goto L15
    L9:
        r7 = r15;
        goto L11
    L5:
        r6 = r14;
        goto L7
    }

    public static /* synthetic */ y b(y r5, ChangedBindAccount.PayPlatform r6, String r7, String r8, String r9, String r10, String r11, String r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = r5.a;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = r5.b;
    L8:
        String r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        r8 = r5.c;
    L11:
        String r0 = r8;
        if ((r13 & 8) == 0) goto L14;
        r9 = r5.d;
    L14:
        String r1 = r9;
        if ((r13 & 16) == 0) goto L17;
        r10 = r5.e;
    L17:
        String r2 = r10;
        if ((r13 & 32) == 0) goto L20;
        r11 = r5.f;
    L20:
        String r3 = r11;
        if ((r13 & 64) == 0) goto L23;
        r12 = r5.g;
    L23:
        ChangedBindAccount.PayPlatform r16 = r6;
        return r5.a(r16, r15, r0, r1, r2, r3, r12);
    }

    @NotNull
    public final y a(@NotNull ChangedBindAccount.PayPlatform r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, @NotNull String r15, @NotNull String r16) {
        Intrinsics.checkNotNullParameter(r10, "platform");
        Intrinsics.checkNotNullParameter(r11, "orderId");
        Intrinsics.checkNotNullParameter(r12, "imageA");
        Intrinsics.checkNotNullParameter(r13, "imageAUrl");
        Intrinsics.checkNotNullParameter(r14, "imageB");
        Intrinsics.checkNotNullParameter(r15, "imageBUrl");
        Intrinsics.checkNotNullParameter(r16, "remark");
        return new y(r10, r11, r12, r13, r14, r15, r16);
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof y) == true) goto L8;
        return false;
    L8:
        y r6 = (y) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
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
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final ChangedBindAccount.PayPlatform f() {
        return this.a;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderInfo(platform=" + this.a + ", orderId=" + this.b + ", imageA=" + this.c + ", imageAUrl=" + this.d + ", imageB=" + this.e + ", imageBUrl=" + this.f + ", remark=" + this.g + ')';
    }
}
