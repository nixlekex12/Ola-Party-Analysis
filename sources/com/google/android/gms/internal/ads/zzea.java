package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzea implements zzdz {
    protected zzdx zzb;
    protected zzdx zzc;
    private zzdx zzd;
    private zzdx zze;
    private ByteBuffer zzf;
    private ByteBuffer zzg;
    private boolean zzh;

    public zzea() {
        ByteBuffer r0 = zzdz.zza;
        this.zzf = r0;
        this.zzg = r0;
        zzdx r1 = zzdx.zza;
        this.zzd = r1;
        this.zze = r1;
        this.zzb = r1;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final zzdx zza(zzdx r1) throws zzdy {
        this.zzd = r1;
        this.zze = zzi(r1);
        if (zzg() == false) goto L6;
        return this.zze;
    L6:
        return zzdx.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    @CallSuper
    public ByteBuffer zzb() {
        ByteBuffer r0 = this.zzg;
        this.zzg = zzdz.zza;
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzc() {
        this.zzg = zzdz.zza;
        this.zzh = false;
        this.zzb = this.zzd;
        this.zzc = this.zze;
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzd() {
        this.zzh = true;
        zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzf() {
        zzc();
        this.zzf = zzdz.zza;
        zzdx r0 = zzdx.zza;
        this.zzd = r0;
        this.zze = r0;
        this.zzb = r0;
        this.zzc = r0;
        zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public boolean zzg() {
        if (this.zze == zzdx.zza) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    @CallSuper
    public boolean zzh() {
        if (this.zzh == true) goto L5;
        return false;
    L5:
        if (this.zzg != zzdz.zza) goto L10;
        return true;
    L10:
        return false;
    }

    protected zzdx zzi(zzdx r1) throws zzdy {
        throw null;
    }

    protected final ByteBuffer zzj(int r2) {
        if (this.zzf.capacity() >= r2) goto L5;
        this.zzf = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());
    L6:
        ByteBuffer r3 = this.zzf;
        this.zzg = r3;
        return r3;
    L5:
        this.zzf.clear();
        goto L6
    }

    protected void zzk() {
    }

    protected void zzl() {
    }

    protected void zzm() {
    }

    protected final boolean zzn() {
        return this.zzg.hasRemaining();
    }
}
