package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcre implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcre(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        VersionInfoParcel r3 = ((zzcjv) this.zza).zza();
        JSONObject r5 = (JSONObject) this.zzb.zzb();
        String r4 = (String) this.zzc.zzb();
        boolean r7 = "native".equals(r4);
        com.google.android.gms.ads.internal.zzu.zzp();
        return new zzbaj(UUID.randomUUID().toString(), r3, r4, r5, false, r7);
    }
}
