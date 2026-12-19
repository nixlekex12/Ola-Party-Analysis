package com.bykv.vk.openvk.preload.geckox.logger;

import android.util.Log;
import com.bykv.vk.openvk.preload.geckox.c.b;

/* JADX INFO: loaded from: classes.dex */
class DefaultLogger implements Logger {
    DefaultLogger() {
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void d(String r1, Object... r2) {
        if (r2 != null) goto L7;
        return;
    L7:
        b.a().a.a(r2);     // Catch: Throwable -> L6
        return;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void e(String r1, String r2, Throwable r3) {
        Log.e(r1, r2, r3);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void w(String r1, String r2) {
        if (r2 != null) goto L4;
        r2 = "";
    L4:
        Log.w(r1, r2);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.logger.Logger
    public void w(String r1, String r2, Throwable r3) {
        Log.w(r1, r2, r3);
    }
}
