package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes3.dex */
final class zzcx extends zzdt {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ zzee zze;

    zzcx(zzee r1, String r2, String r3, Context r4, Bundle r5) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        super(r1, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    public final void zza() {
    L17:
        e = move-exception;
        zzee.zzs(this.zze, e, true, false);
        return;
    L4:
        if (zzee.zzQ(this.zze, this.zza, this.zzb) == false) goto L6;
        String r4 = this.zzb;     // Catch: Exception -> L17
        String r10 = this.zza;     // Catch: Exception -> L17
        String r11 = r4;
        String r9 = zzee.zzi(this.zze);     // Catch: Exception -> L17
    L7:
        Preconditions.checkNotNull(this.zzc);     // Catch: Exception -> L17
        zzee r3 = this.zze;     // Catch: Exception -> L17
        zzee.zzr(r3, r3.zzf(this.zzc, true));     // Catch: Exception -> L17
        if (zzee.zze(this.zze) != null) goto L11;
        Log.w(zzee.zzi(this.zze), "Failed to connect to measurement client.");     // Catch: Exception -> L17
        return;
    L11:
        int r5 = DynamiteModule.getLocalVersion(this.zzc, ModuleDescriptor.MODULE_ID);     // Catch: Exception -> L17
        int r0 = DynamiteModule.getRemoteVersion(this.zzc, ModuleDescriptor.MODULE_ID);     // Catch: Exception -> L17
        int r6 = Math.max(r5, r0);     // Catch: Exception -> L17
        if (r0 >= r5) goto L14;
        boolean r8 = true;
    L15:
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zze))).initialize(ObjectWrapper.wrap(this.zzc), new zzcl(61000, r6, r8, r9, r10, r11, this.zzd, com.google.android.gms.measurement.internal.zzga.zza(this.zzc)), this.zzh);     // Catch: Exception -> L17
        return;
    L14:
        r8 = false;
        goto L15
    L6:
        r9 = null;
        r10 = null;
        r11 = null;
        goto L7
    }
}
