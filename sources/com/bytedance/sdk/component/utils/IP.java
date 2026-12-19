package com.bytedance.sdk.component.utils;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes.dex */
public class IP {
    public static long pvs() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L5
        return ((long) r1.getAvailableBlocks()) * r1.getBlockSize();
    L5:
        return 0;
    }
}
