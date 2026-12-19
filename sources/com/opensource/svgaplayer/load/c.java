package com.opensource.svgaplayer.load;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class c {
    private boolean a;
    private final Handler b;

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3.what != 1) goto L6;
            ((com.opensource.svgaplayer.cache.f) r3.obj).a();
            return true;
        L6:
            return false;
        }
    }

    c() {
        this.b = new Handler(Looper.getMainLooper(), new a());
    }

    synchronized void a(com.opensource.svgaplayer.cache.f<?> r3, boolean r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a == true) goto L8;
        if (r4 == true) goto L8;
        this.a = true;     // Catch: Throwable -> L11
        r3.a();     // Catch: Throwable -> L11
        this.a = false;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L8:
        this.b.obtainMessage(1, r3).sendToTarget();     // Catch: Throwable -> L11
        goto L9
    }
}
