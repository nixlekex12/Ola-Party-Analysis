package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class ChannelData {

    @NotNull
    private final String gid;
    private final int inSeatNum;

    public ChannelData(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.gid = r2;
        this.inSeatNum = r3;
    }

    public static /* synthetic */ ChannelData copy$default(ChannelData r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.gid;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.inSeatNum;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.gid;
    }

    public final int component2() {
        return this.inSeatNum;
    }

    @NotNull
    public final ChannelData copy(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        return new ChannelData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelData) == true) goto L8;
        return false;
    L8:
        ChannelData r6 = (ChannelData) r5;
        if (Intrinsics.c(this.gid, r6.gid) == true) goto L12;
        return false;
    L12:
        if (this.inSeatNum == r6.inSeatNum) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final int getInSeatNum() {
        return this.inSeatNum;
    }

    public int hashCode() {
        return (this.gid.hashCode() * 31) + this.inSeatNum;
    }

    @NotNull
    public String toString() {
        return "ChannelData(gid=" + this.gid + ", inSeatNum=" + this.inSeatNum + ')';
    }
}
