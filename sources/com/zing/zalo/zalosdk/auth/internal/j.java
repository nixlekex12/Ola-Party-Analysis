package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.zing.zalo.zalosdk.core.log.Log;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class j {

    class a implements h.b {
        final /* synthetic */ AtomicInteger a;

        a(j r1, AtomicInteger r2) {
            this.a = r2;
        }

        @Override // com.zing.zalo.zalosdk.auth.internal.h.b
        public void a(Bundle r3) {
            if (r3 != null) goto L21;
        L11:
            AtomicInteger r4 = this.a;
            monitor-enter(r4);
            this.a.notifyAll();     // Catch: Throwable -> L16
            monitor-exit(r4);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            throw th;
        L21:
        L9:
            e = move-exception;
            Log.e(e);
            goto L11
        L4:
            if (r3.getInt("com.zing.zalo.platform.result.ERROR_CODE") != 0) goto L11;
            JSONObject r0 = new JSONObject(r3.getString("com.zing.zalo.platform.result.DATA"));     // Catch: Exception -> L9
            if (r0.has("isUserLogged") == false) goto L11;
            this.a.set(r0.getBoolean("isUserLogged") ? 1 : 0);     // Catch: Exception -> L9
            goto L11
        }
    }

    public j() {
    }

    public int a(Context r4) throws InterruptedException {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L17;
        h r0 = new h(r4, 10001);
        AtomicInteger r5 = new AtomicInteger(-1);
        r0.a(new a(this, r5));
        if (r0.b() == true) goto L7;
        return -1;
    L7:
        monitor-enter(r5);
        r5.wait(5000);     // Catch: Throwable -> L13
        monitor-exit(r5);     // Catch: Throwable -> L13
        return r5.get();
    L13:
        th = move-exception;
        throw th;
    L17:
        throw new IllegalThreadStateException("'isUserLogged' can't run in UI-thread");
    }
}
