package com.yy.hiyo.share.hagoshare.selectpage.channellist.data;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final String e;

    public a(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "channelName");
        Intrinsics.checkNotNullParameter(r4, "vid");
        Intrinsics.checkNotNullParameter(r7, "channelCover");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + b.a(this.d)) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "JoinedChannel(channelId=" + this.a + ", channelName=" + this.b + ", vid=" + this.c + ", ownerUid=" + this.d + ", channelCover=" + this.e + ')';
    }
}
