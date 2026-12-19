package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevc implements zzexv {
    private final Boolean zza;

    public zzevc(Boolean r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Boolean r0 = this.zza;
        Bundle r4 = (Bundle) r3;
        if (r0 == null) goto L6;
        r4.putBoolean("hw_accel", r0.booleanValue());
        return;
    }
}
