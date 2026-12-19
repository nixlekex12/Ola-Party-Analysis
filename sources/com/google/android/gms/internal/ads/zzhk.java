package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhk implements zzha {
    private final zzhy zza;

    @Nullable
    private zzie zzb;

    @Nullable
    private String zzc;
    private int zzd;
    private int zze;
    private boolean zzf;

    public zzhk() {
        this.zza = new zzhy();
        this.zzd = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        this.zze = JosStatusCodes.RTN_CODE_COMMON_ERROR;
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final /* bridge */ /* synthetic */ zzhb zza() {
        return zzg();
    }

    public final zzhk zzb(boolean r1) {
        this.zzf = true;
        return this;
    }

    public final zzhk zzc(int r1) {
        this.zzd = r1;
        return this;
    }

    public final zzhk zzd(int r1) {
        this.zze = r1;
        return this;
    }

    public final zzhk zze(@Nullable zzie r1) {
        this.zzb = r1;
        return this;
    }

    public final zzhk zzf(@Nullable String r1) {
        this.zzc = r1;
        return this;
    }

    public final zzhp zzg() {
        zzhp r9 = new zzhp(this.zzc, this.zzd, this.zze, this.zzf, this.zza, null, false, null);
        zzie r0 = this.zzb;
        if (r0 == null) goto L5;
        r9.zzf(r0);
    L5:
        return r9;
    }
}
