package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class l1 {
    private final Context a;
    private final a b;
    private boolean c;

    private final class a extends BroadcastReceiver implements Runnable {
        private final b a;
        private final Handler b;
        final /* synthetic */ l1 c;

        public a(l1 r1, Handler r2, b r3) {
            this.c = r1;
            this.b = r2;
            this.a = r3;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(r2.getAction()) == false) goto L6;
            this.b.post(this);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l1.a(this.c) == false) goto L6;
            this.a.c();
            return;
        }
    }

    public interface b {
        void c();
    }

    public l1(Context r1, Handler r2, b r3) {
        this.a = r1.getApplicationContext();
        this.b = new a(this, r2, r3);
    }

    static /* synthetic */ boolean a(l1 r0) {
        return r0.c;
    }

    public void a(boolean r4) {
        if (r4 == true) goto L4;
    L7:
        if (r4 == false) goto L9;
        return;
    L9:
        if (this.c == false) goto L13;
        this.a.unregisterReceiver(this.b);
        boolean r5 = false;
    L6:
        this.c = r5;
        return;
    L13:
        return;
    L4:
        if (this.c == true) goto L7;
        this.a.registerReceiver(this.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        r5 = true;
        goto L6
    }
}
