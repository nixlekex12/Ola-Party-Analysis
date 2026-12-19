package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzep extends zzfc {
    zzep(FetchPlaceRequest r7, Locale r8, String r9, boolean r10, zzgx r11) {
        super(r7, r8, r9, false, r11);
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    protected final String zze() {
        return "details/json";
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    public final Map zzf() {
        FetchPlaceRequest r0 = (FetchPlaceRequest) zzb();
        HashMap r1 = new HashMap();
        zzfc.zzg(r1, "placeid", r0.getPlaceId(), null);
        zzfc.zzg(r1, "sessiontoken", r0.getSessionToken(), null);
        zzfc.zzg(r1, "fields", zzfv.zza(r0.getPlaceFields()), null);
        return r1;
    }
}
