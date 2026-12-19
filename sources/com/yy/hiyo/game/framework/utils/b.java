package com.yy.hiyo.game.framework.utils;

import android.os.SystemClock;
import com.yy.hiyo.proto.r;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static long a() {
        long r0 = SystemClock.elapsedRealtime() - r.o().h();
        return r.o().r() + r0;
    }
}
