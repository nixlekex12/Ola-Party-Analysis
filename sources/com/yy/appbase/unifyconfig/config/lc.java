package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class lc extends a {

    @Nullable
    private TodayListDataConfigureData a;

    public lc() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TODAY_LIST_DATA_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (TodayListDataConfigureData) com.yy.base.utils.json.a.j(r2, TodayListDataConfigureData.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        this.a = new TodayListDataConfigureData(new TodayChannelRecommendConfig(0, 0, 3, null));
        return true;
    }
}
