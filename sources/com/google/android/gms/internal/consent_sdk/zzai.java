package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
final class zzai {
    private Application zza;

    private zzai() {
    }

    /* synthetic */ zzai(zzah r1) {
    }

    public final zza zza() {
        zzdp.zzb(this.zza, Application.class);
        return new zzag(this.zza, null);
    }

    public final zzai zzb(Application r1) {
        r1.getClass();
        this.zza = r1;
        return this;
    }
}
