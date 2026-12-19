package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class NetworkData {
    private final int signalStrength;

    @NotNull
    private final String type;

    public NetworkData(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.type = r2;
        this.signalStrength = r3;
    }

    public static /* synthetic */ NetworkData copy$default(NetworkData r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.type;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.signalStrength;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    public final int component2() {
        return this.signalStrength;
    }

    @NotNull
    public final NetworkData copy(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        return new NetworkData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkData) == true) goto L8;
        return false;
    L8:
        NetworkData r6 = (NetworkData) r5;
        if (Intrinsics.c(this.type, r6.type) == true) goto L12;
        return false;
    L12:
        if (this.signalStrength == r6.signalStrength) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getSignalStrength() {
        return this.signalStrength;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.signalStrength;
    }

    @NotNull
    public String toString() {
        return "NetworkData(type=" + this.type + ", signalStrength=" + this.signalStrength + ')';
    }
}
