package com.yy.hiyo.gamelist.growth;

import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesRes;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private GridHorizonModuleData a;

    @Nullable
    private GetAutoRefreshTabGamesRes b;

    public b() {
    }

    @Nullable
    public final GridHorizonModuleData a() {
        return this.a;
    }

    @Nullable
    public final GetAutoRefreshTabGamesRes b() {
        return this.b;
    }

    public final void c(@Nullable GridHorizonModuleData r1) {
        this.a = r1;
    }

    public final void d(@Nullable GetAutoRefreshTabGamesRes r1) {
        this.b = r1;
    }
}
