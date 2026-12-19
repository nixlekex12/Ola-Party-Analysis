package com.yy.hiyo.channel.component.hat.data;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;

    public a(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "svga");
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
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
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "HatConfigInfo(id=" + this.a + ", url=" + this.b + ", svga=" + this.c + ", jumpUrl=" + this.d + ", series=" + this.e + ')';
    }
}
