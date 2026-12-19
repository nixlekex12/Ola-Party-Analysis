package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrl implements zzhkp {
    private final zzhlg zza;

    public zzcrl(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new JSONObject(((zzcvg) this.zza).zza().zzA);
    L5:
        return null;
    }
}
