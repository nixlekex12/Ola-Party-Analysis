package com.google.android.libraries.places.internal;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzfo {
    private final String zza;
    private final String zzb;
    private Locale zzc;
    private Map zzd;

    zzfo(String r2, String r3) {
        this.zzd = new HashMap();
        this.zza = r2;
        zziy.zze(!TextUtils.isEmpty(r3), "API key cannot be empty.");
        this.zzb = r3;
    }

    final zzfo zza(Locale r1) {
        this.zzc = r1;
        return this;
    }

    final zzfo zzb(Map r2) {
        this.zzd = new HashMap(r2);
        return this;
    }

    public final String zzc() {
        Uri.Builder r0 = Uri.parse("https://maps.googleapis.com/").buildUpon();
        r0.appendEncodedPath("maps/api/place/");
        r0.appendEncodedPath(this.zza);
        r0.appendQueryParameter("key", this.zzb);
        Locale r1 = this.zzc;
        if (r1 == null) goto L7;
        String r2 = r1.toLanguageTag();
        if (TextUtils.isEmpty(r2) == true) goto L7;
        r0.appendQueryParameter("language", r2);
    L7:
        Map r3 = this.zzd;
        if (r3 == null) goto L14;
        Iterator r4 = r3.entrySet().iterator();
    L11:
        if (r4.hasNext() == false) goto L14;
        Map.Entry r5 = (Map.Entry) r4.next();
        r0.appendQueryParameter((String) r5.getKey(), (String) r5.getValue());
    L14:
        return r0.build().toString();
    }
}
