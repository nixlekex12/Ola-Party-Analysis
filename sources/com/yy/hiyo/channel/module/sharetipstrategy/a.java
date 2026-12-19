package com.yy.hiyo.channel.module.sharetipstrategy;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class a {

    @SerializedName("gid")
    @NotNull
    private final String a;

    @SerializedName("record_time")
    private final long b;

    public a() {
        this(null, 0, 3, null);
    }

    public a(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(String r1, long r2, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r4 & 2) == 0) goto L8;
        r2 = 0;
    L8:
        this(r1, r2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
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
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "EnterRoomHolder(gid=" + this.a + ", recordTime=" + this.b + ')';
    }
}
