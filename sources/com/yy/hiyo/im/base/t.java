package com.yy.hiyo.im.base;

import android.os.SystemClock;
import com.yy.hiyo.proto.r;

/* JADX INFO: loaded from: classes8.dex */
public class t {
    public static long a() {
        long r0 = SystemClock.elapsedRealtime() - r.o().h();
        return r.o().r() + r0;
    }
}
