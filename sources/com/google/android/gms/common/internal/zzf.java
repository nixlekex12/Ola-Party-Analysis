package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends zza {

    @Nullable
    public final IBinder zze;
    final /* synthetic */ BaseGmsClient zzf;

    @BinderThread
    public zzf(BaseGmsClient r1, @Nullable int r2, @Nullable IBinder r3, Bundle r4) {
        this.zzf = r1;
        super(r1, r2, r4);
        this.zze = r3;
    }

    @Override // com.google.android.gms.common.internal.zza
    protected final void zzb(ConnectionResult r2) {
        if (BaseGmsClient.zzc(this.zzf) == null) goto L5;
        BaseGmsClient.zzc(this.zzf).onConnectionFailed(r2);
    L5:
        this.zzf.onConnectionFailed(r2);
    }

    @Override // com.google.android.gms.common.internal.zza
    protected final boolean zzd() {
        IBinder r2 = this.zze;     // Catch: RemoteException -> L21
        Preconditions.checkNotNull(r2);     // Catch: RemoteException -> L21
        String r3 = r2.getInterfaceDescriptor();     // Catch: RemoteException -> L21
        if (this.zzf.getServiceDescriptor().equals(r3) == true) goto L9;
        String r4 = "service descriptor mismatch: " + this.zzf.getServiceDescriptor() + " vs. " + r3;
    L7:
        Log.w("GmsClient", r4);
        return false;
    L9:
        IInterface r0 = this.zzf.createServiceInterface(this.zze);
        if (r0 != null) goto L12;
    L20:
        return false;
    L12:
        if (BaseGmsClient.zzn(this.zzf, 2, 4, r0) == false) goto L14;
    L15:
        BaseGmsClient.zzg(this.zzf, null);
        BaseGmsClient r1 = this.zzf;
        Bundle r5 = r1.getConnectionHint();
        if (BaseGmsClient.zzb(r1) == null) goto L24;
        BaseGmsClient.zzb(this.zzf).onConnected(r5);
        return true;
    L24:
        return true;
    L14:
        if (BaseGmsClient.zzn(this.zzf, 3, 4, r0) == false) goto L20;
    L21:
        r4 = "service probably died";
        goto L7
    }
}
