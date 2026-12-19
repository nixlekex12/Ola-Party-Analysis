package com.xiaomi.push.service;

import com.xiaomi.push.di;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bj {
    public static di a(di r2) {
        if (r2 == null) goto L6;
        Map<String, String> r0 = r2.f337b;
        if (r0 == null) goto L6;
        r0.remove("score_info");
    L6:
        return r2;
    }
}
