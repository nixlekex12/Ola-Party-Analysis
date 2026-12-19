package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdkn implements zzblp {
    private final WeakReference zza;

    /* synthetic */ zzdkn(zzdkq r1, zzdkm r2) {
        this.zza = new WeakReference(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r3, Map r4) {
        zzdkq r5 = (zzdkq) this.zza.get();
        if (r5 == null) goto L13;
        zzdkq.zzb(r5).onAdClicked();
        zzbeg r0 = zzbep.zzkM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        zzdkq.zzd(r5).zzdG();
        if (TextUtils.isEmpty((CharSequence) r4.get("sccg")) == true) goto L12;
        zzdkq.zzd(r5).zzdf();
        return;
    L12:
        return;
    L11:
        return;
    }
}
