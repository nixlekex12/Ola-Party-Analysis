package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfct extends zzfcb {
    public zzfct(Context r1, Executor r2, zzcjd r3, zzfek r4, zzfcr r5, zzfhm r6, VersionInfoParcel r7) {
        super(r1, r2, r3, r4, r5, r6, r7);
    }

    @Override // com.google.android.gms.internal.ads.zzfcb
    protected final /* bridge */ /* synthetic */ zzcyr zze(zzcsc r1, zzcyv r2, zzdfc r3) {
        zzcrs r4 = this.zza.zzd();
        r4.zzd(r2);
        r4.zzc(r3);
        return r4;
    }
}
