package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzdvh;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends QueryInfoGenerationCallback {
    private final zze zza;
    private final zzdvh zzb;
    private final boolean zzc;
    private final int zzd;
    private final long zze;

    @Nullable
    private final Boolean zzf;

    public zzf(zze r1, boolean r2, int r3, @Nullable Boolean r4, zzdvh r5) {
        this.zza = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zzf = r4;
        this.zzb = r5;
        this.zze = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
    }

    private static long zza() {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        zzbeg r2 = zzbep.zzjR;
        return r0 + ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).longValue();
    }

    private final long zzb() {
        return com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zze;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onFailure(String r11) {
        Pair[] r0 = new Pair[9];
        r0[0] = new Pair("sgf_reason", r11);
        r0[1] = new Pair("se", "query_g");
        r0[2] = new Pair("ad_format", AdFormat.BANNER.name());
        r0[3] = new Pair("rtype", Integer.toString(6));
        r0[4] = new Pair("scar", "true");
        r0[5] = new Pair("lat_ms", Long.toString(zzb()));
        r0[6] = new Pair("sgpc_rn", Integer.toString(this.zzd));
        r0[7] = new Pair("sgpc_lsu", String.valueOf(this.zzf));
        if (true == this.zzc) goto L5;
        String r1 = "0";
    L6:
        r0[8] = new Pair("tpc", r1);
        zzp.zzd(this.zzb, null, "sgpcf", r0);
        zzg r2 = new zzg(null, r11, zza(), this.zzd);
        this.zza.zzf(this.zzc, r2);
        return;
    L5:
        r1 = "1";
        goto L6
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onSuccess(QueryInfo r11) {
        Pair[] r0 = new Pair[8];
        r0[0] = new Pair("se", "query_g");
        r0[1] = new Pair("ad_format", AdFormat.BANNER.name());
        r0[2] = new Pair("rtype", Integer.toString(6));
        r0[3] = new Pair("scar", "true");
        r0[4] = new Pair("lat_ms", Long.toString(zzb()));
        r0[5] = new Pair("sgpc_rn", Integer.toString(this.zzd));
        r0[6] = new Pair("sgpc_lsu", String.valueOf(this.zzf));
        if (true == this.zzc) goto L5;
        String r1 = "0";
    L6:
        r0[7] = new Pair("tpc", r1);
        zzp.zzd(this.zzb, null, "sgpcs", r0);
        zzg r2 = new zzg(r11, "", zza(), this.zzd);
        this.zza.zzf(this.zzc, r2);
        return;
    L5:
        r1 = "1";
        goto L6
    }
}
