package com.applovin.impl;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes.dex */
final class ds {
    private final WifiManager a;
    private WifiManager.WifiLock b;
    private boolean c;
    private boolean d;

    public ds(Context r2) {
        this.a = (WifiManager) r2.getApplicationContext().getSystemService("wifi");
    }

    private void a() {
        WifiManager.WifiLock r0 = this.b;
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
        WifiManager r0 = this.a;
        if (r0 != null) goto L9;
        kc.d("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
        return;
    L9:
        WifiManager.WifiLock r1 = r0.createWifiLock(3, "ExoPlayer:WifiLockManager");
        this.b = r1;
        r1.setReferenceCounted(false);
        goto L10
    }

    public void b(boolean r1) {
        this.d = r1;
        a();
    }
}
