package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class EnterInfo {

    @SerializedName("ogi")
    @NotNull
    private final String openGameId;

    @SerializedName("ogt")
    private final int openGameType;

    public EnterInfo(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "openGameId");
        this.openGameType = r2;
        this.openGameId = r3;
    }

    public static /* synthetic */ EnterInfo copy$default(EnterInfo r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.openGameType;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.openGameId;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.openGameType;
    }

    @NotNull
    public final String component2() {
        return this.openGameId;
    }

    @NotNull
    public final EnterInfo copy(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "openGameId");
        return new EnterInfo(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof EnterInfo) == true) goto L8;
        return false;
    L8:
        EnterInfo r6 = (EnterInfo) r5;
        if (this.openGameType == r6.openGameType) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.openGameId, r6.openGameId) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getOpenGameId() {
        return this.openGameId;
    }

    public final int getOpenGameType() {
        return this.openGameType;
    }

    public int hashCode() {
        return (this.openGameType * 31) + this.openGameId.hashCode();
    }

    @NotNull
    public String toString() {
        return "EnterInfo(openGameType=" + this.openGameType + ", openGameId='" + this.openGameId + "')";
    }
}
