package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzhkp;
import com.google.android.gms.internal.ads.zzhlg;

/* JADX INFO: loaded from: classes2.dex */
public final class CsiParamDefaults_Factory implements zzhkp<CsiParamDefaults> {
    private final zzhlg zza;
    private final zzhlg zzb;

    public CsiParamDefaults_Factory(zzhlg<Context> r1, zzhlg<VersionInfoParcel> r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static CsiParamDefaults_Factory create(zzhlg<Context> r1, zzhlg<VersionInfoParcel> r2) {
        return new CsiParamDefaults_Factory(r1, r2);
    }

    @NonNull
    public static CsiParamDefaults newInstance(@NonNull Context r1, @NonNull VersionInfoParcel r2) {
        return new CsiParamDefaults(r1, r2);
    }

    @NonNull
    public CsiParamDefaults get() {
        return newInstance((Context) this.zza.zzb(), (VersionInfoParcel) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    @NonNull
    public final /* bridge */ /* synthetic */ Object zzb() {
        return get();
    }
}
