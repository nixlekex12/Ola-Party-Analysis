package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzcb;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbd implements zzcb {
    private final zzcb zza;

    public zzbd(zzcb r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final /* bridge */ /* synthetic */ Object zza() {
        Context r0 = ((zzad) this.zza).zzb();
        return new zzbc(r0, r0.getPackageName());
    }
}
