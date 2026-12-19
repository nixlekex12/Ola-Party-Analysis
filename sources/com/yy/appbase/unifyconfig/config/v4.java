package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v4 extends a {

    @Nullable
    private GameTopVideoConfigData a;

    public v4() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_TOP_VIDEO_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (GameTopVideoConfigData) com.yy.base.utils.json.a.j(r2, GameTopVideoConfigData.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        this.a = new GameTopVideoConfigData(0, 0, false, false, 15, null);
        return true;
    }
}
