package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameExtendMsg {

    @NotNull
    private String extendKey;

    @NotNull
    private String extendValue;

    public GameExtendMsg(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "extendKey");
        Intrinsics.checkNotNullParameter(r3, "extendValue");
        this.extendKey = r2;
        this.extendValue = r3;
    }

    public static /* synthetic */ GameExtendMsg copy$default(GameExtendMsg r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.extendKey;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.extendValue;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.extendKey;
    }

    @NotNull
    public final String component2() {
        return this.extendValue;
    }

    @NotNull
    public final GameExtendMsg copy(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "extendKey");
        Intrinsics.checkNotNullParameter(r3, "extendValue");
        return new GameExtendMsg(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameExtendMsg) == true) goto L8;
        return false;
    L8:
        GameExtendMsg r6 = (GameExtendMsg) r5;
        if (Intrinsics.c(this.extendKey, r6.extendKey) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.extendValue, r6.extendValue) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getExtendKey() {
        return this.extendKey;
    }

    @NotNull
    public final String getExtendValue() {
        return this.extendValue;
    }

    public int hashCode() {
        return (this.extendKey.hashCode() * 31) + this.extendValue.hashCode();
    }

    public final void setExtendKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extendKey = r2;
    }

    public final void setExtendValue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extendValue = r2;
    }

    @NotNull
    public String toString() {
        return "GameExtendMsg(extendKey=" + this.extendKey + ", extendValue=" + this.extendValue + ')';
    }
}
