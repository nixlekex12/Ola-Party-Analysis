package com.huawei.hms.support.log;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class HMSDebugger {
    public HMSDebugger() {
    }

    public static void init(Context r1, int r2) {
        HMSLog.init(r1, r2, "HMSSdk");
    }
}
