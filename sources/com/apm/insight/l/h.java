package com.apm.insight.l;

import android.os.Process;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static int a() {
        return new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
    L5:
        return -1;
    }
}
