package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class fl {
    private final Context a;
    private final Handler b;
    private final b c;
    private final AudioManager d;
    private c e;
    private int f;
    private int g;
    private boolean h;

    static /* synthetic */ class a {
    }

    public interface b {
        void a(int r1, boolean r2);

        void d(int r1);
    }

    private final class c extends BroadcastReceiver {
        final /* synthetic */ fl a;

        private c(fl r1) {
            this.a = r1;
        }

        /* synthetic */ c(fl r1, a r2) {
            this(r1);
        }

        private static /* synthetic */ void a(fl r0) {
            fl.b(r0);
        }

        public static /* synthetic */ void b(fl r0) {
            a(r0);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            Handler r4 = fl.a(this.a);
            final fl r5 = this.a;
            r4.post(new ix(r5));
        }
    }

    public fl(Context r2, Handler r3, b r4) {
        Context r5 = r2.getApplicationContext();
        this.a = r5;
        this.b = r3;
        this.c = r4;
        AudioManager r6 = (AudioManager) a1.b((AudioManager) r5.getSystemService("audio"));
        this.d = r6;
        this.f = 3;
        this.g = b(r6, 3);
        this.h = a(r6, this.f);
        c r7 = new c(this, null);
        r5.registerReceiver(r7, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));     // Catch: RuntimeException -> L5
        this.e = r7;     // Catch: RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        kc.c("StreamVolumeManager", "Error registering stream volume receiver", e);
    }

    static /* synthetic */ Handler a(fl r0) {
        return r0.b;
    }

    private static boolean a(AudioManager r2, int r3) {
        if (yp.a < 23) goto L7;
        return hx.a(r2, r3);
    L7:
        if (b(r2, r3) != 0) goto L9;
        return true;
    L9:
        return false;
    }

    private static int b(AudioManager r3, int r4) {
        return r3.getStreamVolume(r4);
    L4:
        e = move-exception;
        kc.c("StreamVolumeManager", "Could not retrieve stream volume for stream type " + r4, e);
        return r3.getStreamMaxVolume(r4);
    }

    static /* synthetic */ void b(fl r0) {
        r0.d();
    }

    private void d() {
        int r0 = b(this.d, this.f);
        boolean r1 = a(this.d, this.f);
        if (this.g == r0) goto L5;
    L6:
        this.g = r0;
        this.h = r1;
        this.c.a(r0, r1);
        return;
    L5:
        if (this.h != r1) goto L6;
    }

    public int a() {
        return this.d.getStreamMaxVolume(this.f);
    }

    public void a(int r2) {
        if (this.f != r2) goto L5;
        return;
    L5:
        this.f = r2;
        d();
        this.c.d(r2);
    }

    public int b() {
        if (yp.a >= 28) goto L7;
        return 0;
    L7:
        return gx.a(this.d, this.f);
    }

    public void c() {
        c r0 = this.e;
        if (r0 == null) goto L12;
        this.a.unregisterReceiver(r0);     // Catch: RuntimeException -> L6
    L8:
        this.e = null;
        return;
    L6:
        e = move-exception;
        kc.c("StreamVolumeManager", "Error unregistering stream volume receiver", e);
        goto L8
    }
}
