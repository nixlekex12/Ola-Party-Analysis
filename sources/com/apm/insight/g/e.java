package com.apm.insight.g;

import com.apm.insight.i;
import com.apm.insight.l.r;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static boolean a(long r7) {
        if (r.a(2) == false) goto L6;
        return true;
    L6:
        if (r.a(Segment.SHARE_MINIMUM) == false) goto L9;
        return false;
    L9:
        if (com.apm.insight.runtime.a.b.c() == (-1)) goto L13;
        if ((r7 - com.apm.insight.runtime.a.b.c()) <= i.i().getLaunchCrashInterval()) goto L13;
    L17:
        return false;
    L13:
        if (i.m() == true) goto L15;
        return true;
    L15:
        if (i.p() == 0) goto L17;
        return true;
    }
}
