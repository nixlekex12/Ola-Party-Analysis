package com.yy.appbase.risk;

import android.content.Context;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import com.yy.yylite.commonbase.hiido.l;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.platform.riskcontrol.sdk.core.report.a {
    public b() {
    }

    @Override // com.platform.riskcontrol.sdk.core.report.a
    public void b(@Nullable String r7, @Nullable Map<String, String> r8) {
        StatisContent r0 = new StatisContent();
        if (r8 == null) goto L9;
        Iterator<Map.Entry<String, String>> r9 = r8.entrySet().iterator();
    L6:
        if (r9.hasNext() == false) goto L9;
        Map.Entry<String, String> r1 = r9.next();
        String r2 = r1.getKey();
        String r3 = r1.getValue();
        m.l("RiskSdk", "reportStatisticContent act: " + r7 + ", key: " + r2 + ", value: " + r3, new Object[0]);
        r0.h(r2, r3);
    L9:
        if (g.f == true) goto L13;
        i.V(r7, r0);
        return;
    }

    @Override // com.platform.riskcontrol.sdk.core.report.a
    @NotNull
    public String c(@Nullable Context r2) {
        String r3 = l.a();
        Intrinsics.checkNotNullExpressionValue(r3, "getHdid()");
        return r3;
    }

    @Override // com.platform.riskcontrol.sdk.core.report.a
    public void d(int r4, @Nullable String r5, long r6, @Nullable String r8) {
        m.l("RiskSdk", "reportReturnCode scode: " + r4 + ", uri: " + r5 + ", timeConsumption: " + r6 + ", code: " + r8, new Object[0]);
        if (g.f == true) goto L6;
        i.Q(r4, r5, r6, r8);
        return;
    }
}
