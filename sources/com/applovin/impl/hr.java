package com.applovin.impl;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
final class hr {
    private final PowerManager a;
    private PowerManager.WakeLock b;
    private boolean c;
    private boolean d;

    public hr(Context r2) {
        this.a = (PowerManager) r2.getApplicationContext().getSystemService("power");
    }

    private void a() {
        PowerManager.WakeLock r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.c == true) goto L8;
    L10:
        r0.release();
        return;
    L8:
        if (this.d == false) goto L10;
        r0.acquire();
    }

    public void a(boolean r4) {
        if (r4 == true) goto L4;
    L10:
        this.c = r4;
        a();
        return;
    L4:
        if (this.b != null) goto L10;
        PowerManager r0 = this.a;
        if (r0 != null) goto L9;
        kc.d("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
        return;
    L9:
        PowerManager.WakeLock r1 = r0.newWakeLock(1, "ExoPlayer:WakeLockManager");
        this.b = r1;
        r1.setReferenceCounted(false);
        goto L10
    }

    public void b(boolean r1) {
        this.d = r1;
        a();
    }
}
