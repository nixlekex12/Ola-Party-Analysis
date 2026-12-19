package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfy implements zzfa {

    @Nullable
    private Message zza;

    @Nullable
    private zzfz zzb;

    private zzfy() {
        throw null;
    }

    /* synthetic */ zzfy(zzfx r1) {
    }

    private final void zzd() {
        this.zza = null;
        this.zzb = null;
        zzfz.zzl(this);
    }

    @Override // com.google.android.gms.internal.ads.zzfa
    public final void zza() {
        Message r0 = this.zza;
        r0.getClass();
        r0.sendToTarget();
        zzd();
    }

    public final zzfy zzb(Message r1, zzfz r2) {
        this.zza = r1;
        this.zzb = r2;
        return this;
    }

    public final boolean zzc(Handler r2) {
        Message r0 = this.zza;
        r0.getClass();
        boolean r3 = r2.sendMessageAtFrontOfQueue(r0);
        zzd();
        return r3;
    }
}
