package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zaz implements zabz {
    final /* synthetic */ zaaa zaa;

    /* synthetic */ zaz(zaaa r1, zay r2) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zaa(@NonNull ConnectionResult r2) {
        zaaa.zaj(this.zaa).lock();
        zaaa.zal(this.zaa, r2);     // Catch: Throwable -> L6
        zaaa.zap(this.zaa);     // Catch: Throwable -> L6
        zaaa.zaj(this.zaa).unlock();
        return;
    L6:
        th = move-exception;
        zaaa.zaj(this.zaa).unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zab(@Nullable Bundle r2) {
        zaaa.zaj(this.zaa).lock();
        zaaa.zal(this.zaa, ConnectionResult.RESULT_SUCCESS);     // Catch: Throwable -> L6
        zaaa.zap(this.zaa);     // Catch: Throwable -> L6
        zaaa.zaj(this.zaa).unlock();
        return;
    L6:
        th = move-exception;
        zaaa.zaj(this.zaa).unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zac(int r3, boolean r4) {
        zaaa.zaj(this.zaa).lock();
        zaaa r0 = this.zaa;     // Catch: Throwable -> L11
        if (zaaa.zav(r0) == false) goto L9;
        zaaa.zam(r0, false);     // Catch: Throwable -> L11
        zaaa.zan(this.zaa, r3, r4);     // Catch: Throwable -> L11
    L6:
        zaaa.zaj(this.zaa).unlock();
        return;
    L9:
        zaaa.zam(r0, true);     // Catch: Throwable -> L11
        zaaa.zah(this.zaa).onConnectionSuspended(r3);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        zaaa.zaj(this.zaa).unlock();
        throw th;
    }
}
