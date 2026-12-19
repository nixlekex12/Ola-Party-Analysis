package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzgfp;

/* JADX INFO: loaded from: classes2.dex */
final class zzai implements zzgfp {
    final /* synthetic */ zzaj zza;

    zzai(zzaj r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r7) {
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r7, "SignalGeneratorImpl.initializeWebViewForSignalCollection");
        zzp.zzd(zzaj.zzp(this.zza), null, "sgf", new Pair[]{new Pair("sgf_reason", r7.getMessage()), new Pair("se", "query_g"), new Pair("ad_format", AdFormat.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("sgi_rn", Integer.toString(zzaj.zzE(this.zza).get()))});
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to initialize webview for loading SDKCore. ", r7);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjI)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzaj.zzD(this.zza).get() == false) goto L7;
        return;
    L7:
        if (zzaj.zzE(this.zza).getAndIncrement() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjJ)).intValue()) goto L12;
        zzaj.zzI(this.zza);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object r7) {
        zzax r8 = (zzax) r7;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Initialized webview successfully for SDKCore.");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjI)).booleanValue() == false) goto L6;
        zzp.zzd(zzaj.zzp(this.zza), null, "sgs", new Pair[]{new Pair("se", "query_g"), new Pair("ad_format", AdFormat.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("sgi_rn", Integer.toString(zzaj.zzE(this.zza).get()))});
        zzaj.zzD(this.zza).set(true);
        return;
    }
}
