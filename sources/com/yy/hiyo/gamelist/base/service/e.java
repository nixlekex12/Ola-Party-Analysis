package com.yy.hiyo.gamelist.base.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final d d;
    private final boolean e;
    private final long f;
    private boolean g;

    public e(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull d r5, boolean r6, long r7) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ e(String r10, String r11, String r12, d r13, boolean r14, long r15, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 4) == 0) goto L5;
        String r4 = "";
    L7:
        if ((r17 & 16) == 0) goto L9;
        boolean r6 = false;
    L11:
        if ((r17 & 32) == 0) goto L13;
        long r7 = com.yy.appbase.account.b.n();
    L14:
        this(r10, r11, r4, r13, r6, r7);
        return;
    L13:
        r7 = r15;
        goto L14
    L9:
        r6 = r14;
        goto L11
    L5:
        r4 = r12;
        goto L7
    }

    @NotNull
    public final d a() {
        return this.d;
    }

    public final boolean b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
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
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.g;
    }

    public final void g(boolean r1) {
        this.g = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int r0 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f);
    }

    @NotNull
    public String toString() {
        return "TabItem(id=" + this.a + ", name=" + this.b + ", icon=" + this.c + ", content=" + this.d + ", hasRedDot=" + this.e + ", uid=" + this.f + ')';
    }
}
