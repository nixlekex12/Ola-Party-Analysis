package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.TypeFilter;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw {
    private static final zzjt zza = null;

    static {
        zzjs r0 = new zzjs();
        r0.zza(TypeFilter.ADDRESS, "address");
        r0.zza(TypeFilter.CITIES, "(cities)");
        r0.zza(TypeFilter.ESTABLISHMENT, "establishment");
        r0.zza(TypeFilter.GEOCODE, "geocode");
        r0.zza(TypeFilter.REGIONS, "(regions)");
        zza = r0.zzb();
    }

    public static String zza(TypeFilter r1) {
        String r2 = (String) zza.get(r1);
        if (r2 != null) goto L6;
        return "";
    L6:
        return r2;
    }
}
