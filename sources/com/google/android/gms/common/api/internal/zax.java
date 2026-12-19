package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zax implements zabz {
    final /* synthetic */ zaaa zaa;

    /* synthetic */ zax(zaaa r1, zaw r2) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zaa(@NonNull ConnectionResult r2) {
        zaaa.zaj(this.zaa).lock();
        zaaa.zak(this.zaa, r2);     // Catch: Throwable -> L6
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
        zaaa.zao(this.zaa, r2);     // Catch: Throwable -> L6
        zaaa.zak(this.zaa, ConnectionResult.RESULT_SUCCESS);     // Catch: Throwable -> L6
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
        zaaa r0 = this.zaa;     // Catch: Throwable -> L15
        if (zaaa.zav(r0) == false) goto L6;
    L13:
        zaaa.zam(this.zaa, false);     // Catch: Throwable -> L15
        zaaa.zan(this.zaa, r3, r4);     // Catch: Throwable -> L15
    L11:
        zaaa.zaj(this.zaa).unlock();
        return;
    L6:
        if (zaaa.zaa(r0) == null) goto L13;
        if (zaaa.zaa(r0).isSuccess() == false) goto L13;
        zaaa.zam(this.zaa, true);     // Catch: Throwable -> L15
        zaaa.zai(this.zaa).onConnectionSuspended(r3);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        zaaa.zaj(this.zaa).unlock();
        throw th;
    }
}
