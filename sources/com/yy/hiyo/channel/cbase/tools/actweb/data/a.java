package com.yy.hiyo.channel.cbase.tools.actweb.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.bean.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final ActivityAction.LinkShowType c;
    private final boolean d;

    @NotNull
    private final String e;

    @NotNull
    private String f;

    public a(int r2, @NotNull String r3, @NotNull ActivityAction.LinkShowType r4, boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "linkType");
        Intrinsics.checkNotNullParameter(r6, "tabIcon");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = "";
    }

    @Override // com.yy.hiyo.wallet.base.bean.c
    public int a() {
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.base.bean.c
    public boolean b(int r2) {
        if (this.a != r2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.bean.c
    public boolean c() {
        if (this.c == ActivityAction.LinkShowType.NEW_WINDOW) goto L5;
    L8:
        return true;
    L5:
        if (this.d == true) goto L8;
        return false;
    }

    public final int d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.e;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int r0 = ((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActWebData(actType=" + this.a + ", url=" + this.b + ", linkType=" + this.c + ", disableTab=" + this.d + ", tabIcon=" + this.e + ')';
    }
}
