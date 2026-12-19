package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexm implements zzexv {
    public final boolean zza;
    public final boolean zzb;
    public final String zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;

    @Nullable
    public final String zzh;

    zzexm(boolean r1, boolean r2, String r3, boolean r4, int r5, int r6, int r7, @Nullable String r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r5) {
        Bundle r6 = (Bundle) r5;
        r6.putString("js", this.zzc);
        r6.putBoolean("is_nonagon", true);
        zzbeg r0 = zzbep.zzdJ;
        r6.putString("extra_caps", (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0));
        r6.putInt("target_api", this.zze);
        r6.putInt("dv", this.zzf);
        r6.putInt("lv", this.zzg);
        zzbeg r1 = zzbep.zzgd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
    L7:
        Bundle r2 = zzfic.zza(r6, "sdk_env");
        r2.putBoolean("mf", ((Boolean) zzbgk.zzc.zze()).booleanValue());
        r2.putBoolean("instant_app", this.zza);
        r2.putBoolean("lite", this.zzb);
        r2.putBoolean("is_privileged_process", this.zzd);
        r6.putBundle("sdk_env", r2);
        Bundle r3 = zzfic.zza(r2, "build_meta");
        r3.putString("cl", "636244245");
        r3.putString("rapid_rc", "dev");
        r3.putString("rapid_rollup", "HEAD");
        r2.putBundle("build_meta", r3);
        return;
    L5:
        if (TextUtils.isEmpty(this.zzh) == true) goto L7;
        r6.putString("ev", this.zzh);
        goto L7
    }
}
