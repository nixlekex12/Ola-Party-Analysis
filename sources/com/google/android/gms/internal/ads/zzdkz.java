package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdkz implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdkz(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        VersionInfoParcel r3 = ((zzcjv) this.zza).zza();
        com.google.android.gms.ads.internal.zzu.zzp();
        return new zzbaj(UUID.randomUUID().toString(), r3, "native", new JSONObject(), false, true);
    }
}
