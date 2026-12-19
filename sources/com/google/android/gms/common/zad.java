package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zau;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"HandlerLeak"})
final class zad extends zau {
    final /* synthetic */ GoogleApiAvailability zaa;
    private final Context zab;

    public zad(GoogleApiAvailability r1, Context r2) {
        this.zaa = r1;
        if (Looper.myLooper() != null) goto L5;
        Looper r3 = Looper.getMainLooper();
    L6:
        super(r3);
        this.zab = r2.getApplicationContext();
        return;
    L5:
        r3 = Looper.myLooper();
        goto L6
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 == 1) goto L6;
        Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + r4);
        return;
    L6:
        int r5 = this.zaa.isGooglePlayServicesAvailable(this.zab);
        if (this.zaa.isUserResolvableError(r5) == false) goto L10;
        this.zaa.showErrorNotification(this.zab, r5);
        return;
    }
}
