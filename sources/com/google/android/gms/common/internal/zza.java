package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
abstract class zza extends zzc {
    public final int zza;

    @Nullable
    public final Bundle zzb;
    final /* synthetic */ BaseGmsClient zzc;

    @BinderThread
    protected zza(BaseGmsClient r2, @Nullable int r3, Bundle r4) {
        this.zzc = r2;
        super(r2, Boolean.TRUE);
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.common.internal.zzc
    protected final /* bridge */ /* synthetic */ void zza(Object r3) {
        PendingIntent r1 = null;
        if (this.zza == 0) goto L5;
        BaseGmsClient.zzi(this.zzc, 1, null);
        Bundle r4 = this.zzb;
        if (r4 == null) goto L11;
        r1 = (PendingIntent) r4.getParcelable("pendingIntent");
    L11:
        zzb(new ConnectionResult(this.zza, r1));
        return;
    L5:
        if (zzd() == true) goto L13;
        BaseGmsClient.zzi(this.zzc, 1, null);
        zzb(new ConnectionResult(8, null));
        return;
    }

    protected abstract void zzb(ConnectionResult r1);

    @Override // com.google.android.gms.common.internal.zzc
    protected final void zzc() {
    }

    protected abstract boolean zzd();
}
