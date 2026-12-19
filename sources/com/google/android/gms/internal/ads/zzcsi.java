package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzcsi extends zzcsf {
    private final Context zzc;
    private final View zzd;

    @Nullable
    private final zzchd zze;
    private final zzfgu zzf;
    private final zzcun zzg;
    private final zzdme zzh;
    private final zzdhk zzi;
    private final zzhkj zzj;
    private final Executor zzk;
    private com.google.android.gms.ads.internal.client.zzq zzl;

    zzcsi(zzcuo r1, Context r2, zzfgu r3, View r4, @Nullable zzchd r5, zzcun r6, zzdme r7, zzdhk r8, zzhkj r9, Executor r10) {
        super(r1);
        this.zzc = r2;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r3;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzj = r9;
        this.zzk = r10;
    }

    public static /* synthetic */ void zzi(zzcsi r2) {
        zzdme r0 = r2.zzh;
        if (r0.zze() != null) goto L10;
        return;
    L10:
        r0.zze().zze((com.google.android.gms.ads.internal.client.zzbu) r2.zzj.zzb(), ObjectWrapper.wrap(r2.zzc));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("RemoteException when notifyAdLoad is called", e);
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final int zza() {
        zzbeg r0 = zzbep.zzhU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        if (this.zzb.zzah == false) goto L11;
        zzbeg r1 = zzbep.zzhV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L11;
        return 0;
    L11:
        return this.zza.zzb.zzb.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final View zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zzd() {
        return this.zzg.zza();
    L4:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final zzfgu zze() {
        com.google.android.gms.ads.internal.client.zzq r0 = this.zzl;
        if (r0 != null) goto L5;
        zzfgt r1 = this.zzb;
        if (r1.zzad == false) goto L19;
        Iterator r2 = r1.zza.iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        String r3 = (String) r2.next();
        if (r3 == null) goto L10;
        if (r3.contains("FirstParty") == false) goto L10;
    L16:
        View r4 = this.zzd;
        return new zzfgu(r4.getWidth(), r4.getHeight(), false);
    L19:
        return (zzfgu) this.zzb.zzs.get(0);
    L5:
        return zzfhu.zzb(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final zzfgu zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final void zzg() {
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final void zzh(ViewGroup r3, com.google.android.gms.ads.internal.client.zzq r4) {
        if (r3 == null) goto L7;
        zzchd r0 = this.zze;
        if (r0 == null) goto L8;
        r0.zzaj(zzcix.zzc(r4));
        r3.setMinimumHeight(r4.zzc);
        r3.setMinimumWidth(r4.zzf);
        this.zzl = r4;
        return;
    L8:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcup
    public final void zzj() {
        Runnable r0 = new zzcsh(this);
        this.zzk.execute(r0);
        super.zzj();
    }
}
