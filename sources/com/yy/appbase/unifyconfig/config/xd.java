package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class xd {

    @SerializedName("frameRateLow")
    private final int a;

    @SerializedName("frameRateMid")
    private final int b;

    @SerializedName("frameRateHigh")
    private final int c;

    @SerializedName("gid")
    @NotNull
    private final String d;

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof xd) == true) goto L8;
        return false;
    L8:
        xd r6 = (xd) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "YYRTPrefConfigItem(frameRateLow=" + this.a + ", frameRateMiddle=" + this.b + ", frameRateHigh=" + this.c + ", gameId=" + this.d + ')';
    }
}
