package com.google.android.gms.ads.nonagon.util.logging.csi;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzhkp;

/* JADX INFO: loaded from: classes2.dex */
public final class CsiUrlBuilder_Factory implements zzhkp<CsiUrlBuilder> {
    public CsiUrlBuilder_Factory() {
    }

    @NonNull
    public static CsiUrlBuilder_Factory create() {
        return zza.zza();
    }

    @NonNull
    public static CsiUrlBuilder newInstance() {
        return new CsiUrlBuilder();
    }

    @NonNull
    public CsiUrlBuilder get() {
        return newInstance();
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    @NonNull
    public final /* bridge */ /* synthetic */ Object zzb() {
        return get();
    }
}
