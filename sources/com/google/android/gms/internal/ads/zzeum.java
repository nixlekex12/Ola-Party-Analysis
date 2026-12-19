package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeum implements zzexv {
    public final Bundle zza;

    public zzeum(Bundle r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        ((Bundle) r3).putBundle("content_info", this.zza);
    }
}
