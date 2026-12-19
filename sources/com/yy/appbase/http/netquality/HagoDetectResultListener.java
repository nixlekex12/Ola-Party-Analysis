package com.yy.appbase.http.netquality;

import com.yy.appbase.http.GraceConfigManager;
import com.yy.appbase.http.NetworkMonitorConfig;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HagoDetectResultListener implements com.hiyo.netquality.monitor.a.c {

    @Nullable
    private Boolean isEnableReport;

    @NotNull
    private final String tag;

    public HagoDetectResultListener() {
        this.tag = "GraceHostDetect";
    }

    private final void doReport(String r3, String r4) {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("net_monitor");
        r0.E(r4);
        r0.G(r3);
        r0.F(String.valueOf(com.yy.appbase.account.b.n()));
        StatReporter.i(r0);
    }

    private final Boolean isEnableReport() {
        if (this.isEnableReport != null) goto L11;
        NetworkMonitorConfig r0 = GraceConfigManager.INSTANCE.getNetMonitorConfig();
        if (r0 == null) goto L11;
        int r1 = Integer.valueOf(r0.getStatSampling()).intValue();
        boolean r3 = false;
        if (l.l(new IntRange(0, 100), Random.Default) > r1) goto L9;
        r3 = true;
    L9:
        this.isEnableReport = Boolean.valueOf(r3);
    L11:
        return this.isEnableReport;
    }

    @Override // com.hiyo.netquality.monitor.a.c
    public void onResult(@NotNull String r4, @NotNull com.hiyo.netquality.monitor.helper.c r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "host");
        Intrinsics.checkNotNullParameter(r5, "result");
        StringBuilder r0 = new StringBuilder();
        r0.append("host detect result: host:");
        r0.append(r4);
        r0.append(";");
        r0.append("netType: ");
        r0.append(r5.b().name());
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
        r0.append(";excInfo:");
        r0.append(r6);
    L11:
        r0.append(";result:");
        Map<String, Object> r7 = r5.a();
        if (r7 == null) goto L19;
        Set<Map.Entry<String, Object>> r8 = r7.entrySet();
        if (r8 == null) goto L19;
        Iterator<T> r9 = r8.iterator();
    L17:
        if (r9.hasNext() == false) goto L19;
        r0.append(com.yy.base.utils.json.a.o(((Map.Entry) r9.next()).getValue()));
    L19:
        String r10 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "sb.toString()");
        m.l(this.tag, "host check result:" + r10, new Object[0]);
        if (Intrinsics.c(isEnableReport(), Boolean.TRUE) == false) goto L24;
        doReport(r10, r4);
        return;
    L24:
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }
}
