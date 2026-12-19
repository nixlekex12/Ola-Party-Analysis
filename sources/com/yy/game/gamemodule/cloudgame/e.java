package com.yy.game.gamemodule.cloudgame;

import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.core.player.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.yy.hiyo.game.framework.a {
    public e(@Nullable m r1, int r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    @Nullable
    public com.yy.hiyo.game.framework.match.a tO(@Nullable com.yy.hiyo.game.service.protocol.d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    @NotNull
    public s uO(@Nullable com.yy.hiyo.game.service.protocol.c r2) {
        s r3 = this.a;
        Intrinsics.checkNotNullExpressionValue(r3, "mPlayer");
        return r3;
    }

    @Override // com.yy.hiyo.game.framework.a
    @Nullable
    public com.yy.hiyo.game.framework.b vO(@Nullable com.yy.hiyo.game.service.protocol.e r1) {
        return null;
    }
}
