package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.splitinstall.internal.zzbp;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class zzbb extends zzbp {
    final TaskCompletionSource zza;
    final /* synthetic */ zzbc zzb;

    zzbb(zzbc r1, TaskCompletionSource r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    public void zzb(int r3, Bundle r4) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onCancelInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    public void zzc(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onDeferredInstall", new Object[0]);
    }

    public void zzd(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onDeferredLanguageInstall", new Object[0]);
    }

    public void zze(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onDeferredLanguageUninstall", new Object[0]);
    }

    public void zzf(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onDeferredUninstall", new Object[0]);
    }

    public void zzg(int r3, Bundle r4) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onGetSession(%d)", new Object[]{Integer.valueOf(r3)});
    }

    public void zzh(List r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onGetSessionStates", new Object[0]);
    }

    public void zzi(int r3, Bundle r4) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onStartInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzj(int r3, Bundle r4) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onCompleteInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzk(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onCompleteInstallForAppUpdate", new Object[0]);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzl(Bundle r5) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        int r6 = r5.getInt("error_code");
        zzbc.zzk().zzb("onError(%d)", new Object[]{Integer.valueOf(r6)});
        this.zza.trySetException(new SplitInstallException(r6));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzm(Bundle r3) throws RemoteException {
        this.zzb.zza.zzu(this.zza);
        zzbc.zzk().zzd("onGetSplitsForAppUpdate", new Object[0]);
    }
}
