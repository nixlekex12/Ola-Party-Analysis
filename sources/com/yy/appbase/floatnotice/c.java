package com.yy.appbase.floatnotice;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private final int a;

    @NotNull
    private final String b;

    public c(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ c(int r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = "";
    L8:
        this(r1, r2);
    }

    public final void a(@NotNull RecycleImageView r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        if (p1.G(this.b) == false) goto L5;
    L8:
        g.R(r3, this.b, this.a);
        return;
    L5:
        if (this.a > 0) goto L8;
        r3.setBackgroundToNull();
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(c.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.floatnotice.ImageIcon");
        c r6 = (c) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }
}
