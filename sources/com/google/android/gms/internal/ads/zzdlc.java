package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlc extends zzbhr {
    private final zzdlt zza;
    private IObjectWrapper zzb;

    public zzdlc(zzdlt r1) {
        this.zza = r1;
    }

    private static float zzb(IObjectWrapper r2) {
        if (r2 == null) goto L16;
        Drawable r3 = (Drawable) ObjectWrapper.unwrap(r2);
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        if (r3.getIntrinsicWidth() != (-1)) goto L9;
        return 0.0f;
    L9:
        if (r3.getIntrinsicHeight() != (-1)) goto L11;
        return 0.0f;
    L11:
        return r3.getIntrinsicWidth() / r3.getIntrinsicHeight();
    L16:
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final float zze() throws RemoteException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgv)).booleanValue() == true) goto L6;
        return 0.0f;
    L6:
        if (this.zza.zzb() == 0.0f) goto L10;
        return this.zza.zzb();
    L10:
        if (this.zza.zzj() != null) goto L33;
        IObjectWrapper r0 = this.zzb;
        if (r0 != null) goto L36;
        zzbhv r1 = this.zza.zzm();
        if (r1 != null) goto L22;
        return 0.0f;
    L22:
        if (r1.zzd() != (-1)) goto L24;
    L26:
        float r2 = 0.0f;
    L28:
        if (r2 != 0.0f) goto L32;
        return zzb(r1.zzf());
    L32:
        return r2;
    L24:
        if (r1.zzc() == (-1)) goto L26;
        r2 = r1.zzd() / r1.zzc();
        goto L28
    L36:
        return zzb(r0);
    L33:
        return this.zza.zzj().zze();
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Remote exception getting video controller aspect ratio.", e);
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final float zzf() throws RemoteException {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return 0.0f;
    L6:
        if (this.zza.zzj() != null) goto L8;
        return 0.0f;
    L8:
        return this.zza.zzj().zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final float zzg() throws RemoteException {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return 0.0f;
    L6:
        if (this.zza.zzj() != null) goto L8;
        return 0.0f;
    L8:
        return this.zza.zzj().zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zzh() throws RemoteException {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        return null;
    L7:
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    @Nullable
    public final IObjectWrapper zzi() throws RemoteException {
        IObjectWrapper r0 = this.zzb;
        if (r0 == null) goto L5;
        return r0;
    L5:
        zzbhv r1 = this.zza.zzm();
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final void zzj(IObjectWrapper r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final boolean zzk() throws RemoteException {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        return false;
    L7:
        return this.zza.zzaf();
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final boolean zzl() throws RemoteException {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return false;
    L6:
        if (this.zza.zzj() == null) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbhs
    public final void zzm(zzbjd r3) {
        zzbeg r0 = zzbep.zzgw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return;
    L6:
        if ((this.zza.zzj() instanceof zzcif) == false) goto L9;
        ((zzcif) this.zza.zzj()).zzv(r3);
        return;
    }
}
