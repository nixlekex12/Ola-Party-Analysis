package com.yy.hiyo.pk.base.audio.bean;

import biz.UserInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    private final UserInfo a;
    private final long b;
    private boolean c;
    private final boolean d;
    private boolean e;

    public d(@NotNull UserInfo r2, long r3, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "user");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
    }

    public /* synthetic */ d(UserInfo r8, long r9, boolean r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 4) == 0) goto L5;
        boolean r5 = false;
    L7:
        if ((r13 & 8) == 0) goto L9;
        boolean r6 = false;
    L10:
        this(r8, r9, r5, r6);
        return;
    L9:
        r6 = r12;
        goto L10
    L5:
        r5 = r11;
        goto L7
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final UserInfo b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean e() {
        return this.c;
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
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public final void f(boolean r1) {
        this.e = r1;
    }

    public final void g(boolean r1) {
        this.c = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
        boolean r1 = this.c;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.d;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    @NotNull
    public String toString() {
        return "PkGiftScore(user=" + this.a + ", giftPkValue=" + this.b + ", isShow=" + this.c + ", isJoin=" + this.d + ')';
    }
}
