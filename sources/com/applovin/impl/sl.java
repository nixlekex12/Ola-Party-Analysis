package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class sl implements j3 {
    protected sl() {
    }

    @Override // com.applovin.impl.j3
    public long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.applovin.impl.j3
    public ha a(Looper r3, Handler.Callback r4) {
        return new tl(new Handler(r3, r4));
    }

    @Override // com.applovin.impl.j3
    public void b() {
    }

    @Override // com.applovin.impl.j3
    public long c() {
        return SystemClock.elapsedRealtime();
    }
}
