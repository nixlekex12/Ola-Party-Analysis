package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzfc extends zzdv {

    @Nullable
    private final Locale zza;
    private final String zzb;
    private final zzgx zzc;

    protected zzfc(zzgl r1, @Nullable Locale r2, String r3, boolean r4, zzgx r5) {
        super(r1);
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r5;
    }

    protected static void zzg(Map r0, String r1, @Nullable Object r2, @Nullable Object r3) {
        if (r2 == null) goto L4;
        String r4 = r2.toString();
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r0.put(r1, r4);
        return;
    L9:
        return;
    L4:
        r4 = null;
        goto L6
    }

    @Override // com.google.android.libraries.places.internal.zzdv
    protected final String zzc() {
        zzfo r0 = new zzfo(zze(), this.zzb);
        r0.zza(this.zza);
        r0.zzb(zzf());
        return r0.zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzdv
    protected final Map zzd() {
        HashMap r0 = new HashMap();
        r0.putAll(this.zzc.zza());
        r0.put("X-Places-Android-Sdk", "3.1.0");
        return r0;
    }

    protected abstract String zze();

    protected abstract Map zzf();
}
