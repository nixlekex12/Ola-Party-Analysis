package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public Context a;
    public a0 b;
    public ServiceConnection c;

    public class a implements ServiceConnection {
        public final /* synthetic */ b a;

        public a(b r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName r2, IBinder r3) {
            b r4 = this.a;
            r4.b = new a0.a(r3);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName r1) {
        }
    }

    public b(Context r2) {
        this.c = new a(this);
        this.a = r2;
    }

    public final void a(q r5) {
        Intent r0 = new Intent();     // Catch: Throwable -> L9
        r0.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");     // Catch: Throwable -> L9
        if (this.a.bindService(r0, this.c, 1) == false) goto L7;
        a0 r1 = this.b;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r.a r2 = (r.a) r5;     // Catch: Throwable -> L9
        r2.a(((a0.a) r1).b(), false);     // Catch: Throwable -> L9
    L12:
        return;
    L7:
        ((r.a) r5).a.a.a("no oaid");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r.a r6 = (r.a) r5;
        r6.a(th.getMessage());
    }
}
