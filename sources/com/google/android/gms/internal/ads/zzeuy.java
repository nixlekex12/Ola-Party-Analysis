package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeuy implements zzexv {
    private final boolean zza;

    public zzeuy(boolean r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        ((Bundle) r3).putBoolean("is_gbid", this.zza);
    }
}
