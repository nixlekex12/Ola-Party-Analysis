package com.yy.hiyo.user.profile.userlevel;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoRes;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    private final GetUserLevelInfoRes a;

    @NotNull
    private final GetUserLevelStaticDataRes b;

    public c(@NotNull GetUserLevelInfoRes r2, @NotNull GetUserLevelStaticDataRes r3) {
        Intrinsics.checkNotNullParameter(r2, "levelData");
        Intrinsics.checkNotNullParameter(r3, "rewardData");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final GetUserLevelInfoRes a() {
        return this.a;
    }

    @NotNull
    public final GetUserLevelStaticDataRes b() {
        return this.b;
    }
}
