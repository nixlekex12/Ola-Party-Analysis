package com.yy.hiyo.game.framework.report.metric;

import android.text.TextUtils;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static void a(String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        m.l("GameMetricHelper", "reportToMetric uri: %s  time: %s  code: %s", new Object[]{r2, Long.valueOf(r3), "0000_" + r5});
    }
}
