package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zaal implements BaseGmsClient.ConnectionProgressReportCallbacks {
    private final WeakReference zaa;
    private final Api zab;
    private final boolean zac;

    public zaal(zaaw r2, Api r3, boolean r4) {
        this.zaa = new WeakReference(r2);
        this.zab = r3;
        this.zac = r4;
    }

    static /* bridge */ /* synthetic */ boolean zaa(zaal r0) {
        return r0.zac;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(@NonNull ConnectionResult r5) {
        zaaw r0 = (zaaw) this.zaa.get();
        if (r0 != null) goto L6;
        return;
    L6:
        if (Looper.myLooper() != zaaw.zak(r0).zag.getLooper()) goto L8;
        boolean r1 = true;
    L9:
        Preconditions.checkState(r1, "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        zaaw.zap(r0).lock();
    L21:
        th = move-exception;
        zaaw.zap(r0).unlock();
        throw th;
    L11:
        if (zaaw.zaw(r0, 0) == true) goto L15;
    L12:
        zaaw.zap(r0).unlock();
        return;
    L15:
        if (r5.isSuccess() == true) goto L18;
        zaaw.zat(r0, r5, this.zab, this.zac);     // Catch: Throwable -> L21
    L18:
        if (zaaw.zax(r0) == false) goto L12;
        zaaw.zau(r0);     // Catch: Throwable -> L21
        goto L12
    L8:
        r1 = false;
        goto L9
    }
}
