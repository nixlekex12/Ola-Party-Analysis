package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;

/* JADX INFO: loaded from: classes3.dex */
final class zzl {
    private final Application zza;
    private final zzap zzb;

    zzl(Application r1, zzap r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ Application zza(zzl r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzap zzb(zzl r0) {
        return r0.zzb;
    }

    final zzci zzc(Activity r8, ConsentRequestParameters r9) throws zzg {
        ConsentDebugSettings r0 = r9.getConsentDebugSettings();
        if (r0 != null) goto L6;
        r0 = new ConsentDebugSettings.Builder(this.zza).build();
    L6:
        return zzn.zza(new zzn(this, r8, r0, r9, null));
    }
}
