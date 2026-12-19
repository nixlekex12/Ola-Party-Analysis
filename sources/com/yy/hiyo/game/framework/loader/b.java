package com.yy.hiyo.game.framework.loader;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends g {
    public b(@Nullable com.yy.framework.core.m r2, @NotNull BaseGameLoader.b r3) {
        Intrinsics.checkNotNullParameter(r3, "iGameloaderCallback");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.game.framework.loader.g, com.yy.hiyo.game.framework.loader.e
    @NotNull
    public i Ao() {
        return new i();
    }

    @Override // com.yy.hiyo.game.framework.loader.g, com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void MO(@Nullable String r1, @Nullable String r2, @NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        LO().q(1);
        String r4 = r3.getGamePkgName();
        Intrinsics.checkNotNullExpressionValue(r4, "gameInfo.gamePkgName");
        QO(r4);
        TO(zO(yO()));
    }

    @Override // com.yy.hiyo.game.framework.loader.g, com.yy.hiyo.game.framework.loader.e
    @Nullable
    public String co(long r1) {
        return "";
    }

    @Override // com.yy.hiyo.game.framework.loader.g, com.yy.hiyo.game.framework.loader.e
    public boolean vC() {
        return false;
    }
}
