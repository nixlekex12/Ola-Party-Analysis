package com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame;

import com.yy.hiyo.channel.base.bean.BaseRoomGameData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    private final BaseRoomGameData.b a;

    public c(@NotNull BaseRoomGameData.b r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a = r2;
    }

    @NotNull
    public final BaseRoomGameData.b a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((c) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseGameEntry(gameInfo=" + this.a + ')';
    }
}
