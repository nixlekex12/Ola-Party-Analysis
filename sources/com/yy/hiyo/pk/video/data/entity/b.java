package com.yy.hiyo.pk.video.data.entity;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.ConnectInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private String a;

    @NotNull
    private final ConnectInfo b;

    public b(@Nullable String r2, @NotNull ConnectInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final ConnectInfo a() {
        return this.b;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        String r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (r1 * 31) + this.b.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "PkConnectStatus(pkId=" + this.a + ", info=" + this.b + ')';
    }
}
