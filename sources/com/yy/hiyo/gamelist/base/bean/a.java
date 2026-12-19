package com.yy.hiyo.gamelist.base.bean;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final int a;

    @Nullable
    private View b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public a(@CollectFrom int r2, @Nullable View r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final View a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final void e(@Nullable View r1) {
        this.b = r1;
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
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        View r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((r0 + r2) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "CollectParam(from=" + this.a + ", anchor=" + this.b + ", icon=" + this.c + ", gid=" + this.d + ')';
    }
}
