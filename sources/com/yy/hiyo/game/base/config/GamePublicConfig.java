package com.yy.hiyo.game.base.config;

import com.yy.appbase.extensions.b;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GamePublicConfig extends a {
    private GamePublicData gamePublicData;

    public GamePublicConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_PUBLIC;
    }

    @Nullable
    public final GamePublicData getSessionCountData() {
        GamePublicData r0 = this.gamePublicData;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("gamePublicData");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        Object r5 = com.yy.base.utils.json.a.j(r4, GamePublicData.class);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…mePublicData::class.java)");     // Catch: Exception -> L4
        this.gamePublicData = (GamePublicData) r5;     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.d(b.a(this), "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
