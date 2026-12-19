package com.google.android.libraries.places.internal;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.e;
import com.google.gson.f;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfb {
    private final e zza;

    public zzfb() {
        this.zza = new f().i(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).b();
    }

    public final Object zza(String r3, Class r4) throws zzdx {
        return this.zza.l(r3, r4);
    L5:
        throw new zzdx("Could not convert JSON string to " + r4.getName() + " due to syntax errors.");
    }
}
