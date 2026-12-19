package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;

/* JADX INFO: loaded from: classes3.dex */
final class zzv implements zzf {
    final /* synthetic */ SplitInstallSessionState zza;
    final /* synthetic */ Intent zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ zzx zzd;

    zzv(zzx r1, SplitInstallSessionState r2, Intent r3, Context r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zza() {
        zzx.zzh(this.zzd, this.zza, 5, 0);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzb(@SplitInstallErrorCode int r4) {
        zzx.zzh(this.zzd, this.zza, 6, r4);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzc() {
        if (this.zzb.getBooleanExtra("triggered_from_app_after_verification", false) == true) goto L6;
        this.zzb.putExtra("triggered_from_app_after_verification", true);
        this.zzc.sendBroadcast(this.zzb);
        return;
    L6:
        zzx.zzf(this.zzd).zzb("Splits copied and verified more than once.", new Object[0]);
    }
}
