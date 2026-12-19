package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzex extends zzfc {
    private final Location zza;
    private final zzjq zzb;

    zzex(FindCurrentPlaceRequest r7, Location r8, zzjq r9, Locale r10, String r11, boolean r12, zzgx r13) {
        super(r7, r10, r11, false, r13);
        this.zza = r8;
        this.zzb = r9;
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    protected final String zze() {
        return "findplacefromuserlocation/json";
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    public final Map zzf() {
        FindCurrentPlaceRequest r0 = (FindCurrentPlaceRequest) zzb();
        HashMap r1 = new HashMap();
        zzfc.zzg(r1, "location", zzfu.zza(this.zza), null);
        zzfc.zzg(r1, "wifiaccesspoints", zzfu.zze(this.zzb, 4000), null);
        Location r2 = this.zza;
        if (r2 != null) goto L5;
    L4:
        Integer r3 = null;
    L10:
        zzfc.zzg(r1, "precision", r3, null);
        zzfc.zzg(r1, "timestamp", Long.valueOf(this.zza.getTime()), null);
        zzfc.zzg(r1, "fields", zzfv.zza(r0.getPlaceFields()), null);
        return r1;
    L5:
        float r4 = r2.getAccuracy();
        if (r2.hasAccuracy() == false) goto L4;
        if (r4 <= 0.0f) goto L4;
        r3 = Integer.valueOf(Math.round(r4 * 100.0f));
        goto L10
    }
}
