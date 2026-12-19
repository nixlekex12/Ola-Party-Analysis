package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    private zzac zza;

    private zzc() {
    }

    /* synthetic */ zzc(zzb r1) {
    }

    public final zzc zza(zzac r1) {
        this.zza = r1;
        return this;
    }

    public final zzp zzb() {
        zzac r0 = this.zza;
        if (r0 == null) goto L7;
        return new zze(r0, null);
    L7:
        throw new IllegalStateException(String.valueOf(zzac.class.getCanonicalName()).concat(" must be set"));
    }
}
