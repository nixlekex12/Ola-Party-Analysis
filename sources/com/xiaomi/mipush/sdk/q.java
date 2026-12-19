package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
final class q implements Runnable {
    final /* synthetic */ Context a;

    q(Context r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        PackageInfo r0 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 4612);     // Catch: Throwable -> L4
        p.b(this.a);     // Catch: Throwable -> L4
        p.a(this.a, r0);     // Catch: Throwable -> L4
        p.b(this.a, r0);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("ManifestChecker", "", th);
    }
}
