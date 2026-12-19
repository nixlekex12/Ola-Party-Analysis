package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zza {
    final /* synthetic */ BaseGmsClient zze;

    @BinderThread
    public zzg(BaseGmsClient r1, @Nullable int r2, Bundle r3) {
        this.zze = r1;
        super(r1, r2, null);
    }

    @Override // com.google.android.gms.common.internal.zza
    protected final void zzb(ConnectionResult r2) {
        if (this.zze.enableLocalFallback() == true) goto L5;
    L8:
        this.zze.zzc.onReportServiceBinding(r2);
        this.zze.onConnectionFailed(r2);
        return;
    L5:
        if (BaseGmsClient.zzo(this.zze) == false) goto L8;
        BaseGmsClient.zzk(this.zze, 16);
    }

    @Override // com.google.android.gms.common.internal.zza
    protected final boolean zzd() {
        this.zze.zzc.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
        return true;
    }
}
