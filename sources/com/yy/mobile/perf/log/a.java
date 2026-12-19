package com.yy.mobile.perf.log;

import android.util.Log;

/* JADX INFO: loaded from: classes10.dex */
class a implements b {
    a() {
    }

    @Override // com.yy.mobile.perf.log.b
    public void a(String r1, String r2, Object... r3) {
        Log.e(r1, String.format(r2, r3));
    }

    @Override // com.yy.mobile.perf.log.b
    public void d(String r1, String r2, Object... r3) {
    }
}
