package com.yy.hiyo.pk.video.data.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final List<l> d;
    private boolean e;

    public e(long r2, long r4, @NotNull String r6, @NotNull List<l> r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r7, "reward");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
    }

    public /* synthetic */ e(long r10, long r12, String r14, List r15, boolean r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 16) == 0) goto L5;
        boolean r8 = false;
    L6:
        this(r10, r12, r14, r15, r8);
        return;
    L5:
        r8 = r16;
        goto L6
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final long b() {
        return this.b;
    }

    @NotNull
    public final List<l> c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(boolean r1) {
        this.e = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "PkLevelUpgrade(stage=" + this.a + ", lv=" + this.b + ", icon=" + this.c + ", reward=" + this.d + ", isDeal=" + this.e + ')';
    }
}
