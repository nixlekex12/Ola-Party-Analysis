package com.yy.hago.xlog;

import tv.athena.klog.api.LogLevel;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static final int a = 0;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 0;

    static {
        LogLevel r0 = LogLevel.INSTANCE;
        a = r0.getLEVEL_VERBOSE();
        b = r0.getLEVEL_DEBUG();
        c = r0.getLEVEL_INFO();
        d = r0.getLEVEL_WARN();
        e = r0.getLEVEL_ERROR();
    }
}
