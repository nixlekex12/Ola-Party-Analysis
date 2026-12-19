package com.yy.hiyo.metric;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.StatisticsSampleConfig;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.m;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a implements m {
    public a() {
    }

    @Override // com.yy.yylite.commonbase.hiido.m
    public boolean a(@NonNull String r3, @Nullable Map<String, String> r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.STATISTICS_SAMPLE_CONFIG);
        if ((r0 instanceof StatisticsSampleConfig) == false) goto L5;
        StatisticsSampleConfig r1 = (StatisticsSampleConfig) r0;
    L7:
        return r1.g(r3, r4);
    L5:
        r1 = new StatisticsSampleConfig();
        goto L7
    }

    @Override // com.yy.yylite.commonbase.hiido.m
    public boolean b(@NonNull String r3, @NonNull StatisContent r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.STATISTICS_SAMPLE_CONFIG);
        if ((r0 instanceof StatisticsSampleConfig) == false) goto L5;
        StatisticsSampleConfig r1 = (StatisticsSampleConfig) r0;
    L7:
        return r1.f(r3, r4);
    L5:
        r1 = new StatisticsSampleConfig();
        goto L7
    }
}
