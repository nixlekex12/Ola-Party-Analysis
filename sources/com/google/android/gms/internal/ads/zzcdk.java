package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcdk extends TextureView implements zzceh {
    protected final zzcdy zza;
    protected final zzcei zzb;

    public zzcdk(Context r2) {
        super(r2);
        this.zza = new zzcdy();
        this.zzb = new zzcei(r2, this);
    }

    public void zzA(int r1) {
    }

    public void zzB(int r1) {
    }

    public void zzC(@Nullable String r1, @Nullable String[] r2, @Nullable Integer r3) {
        zzs(r1);
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract int zzc();

    public abstract int zzd();

    public abstract int zze();

    public abstract long zzf();

    public abstract long zzg();

    public abstract long zzh();

    public abstract String zzj();

    public abstract void zzn();

    public abstract void zzo();

    public abstract void zzp();

    public abstract void zzq(int r1);

    public abstract void zzr(zzcdj r1);

    public abstract void zzs(@Nullable String r1);

    public abstract void zzt();

    public abstract void zzu(float r1, float r2);

    @Nullable
    public Integer zzw() {
        return null;
    }

    public void zzx(int r1) {
    }

    public void zzy(int r1) {
    }

    public void zzz(int r1) {
    }
}
