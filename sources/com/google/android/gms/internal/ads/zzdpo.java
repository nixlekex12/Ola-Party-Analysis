package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdpo {
    private final zzfho zza;
    private final Executor zzb;
    private final zzdsd zzc;
    private final zzdqy zzd;
    private final Context zze;
    private final zzdvc zzf;
    private final zzfoe zzg;
    private final zzefz zzh;

    public zzdpo(zzfho r1, Executor r2, zzdsd r3, Context r4, zzdvc r5, zzfoe r6, zzefz r7, zzdqy r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzd = r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzh(zzchd r9) {
        zzj(r9);
        r9.zzag("/video", zzblo.zzl);
        r9.zzag("/videoMeta", zzblo.zzm);
        r9.zzag("/precache", new zzcfq());
        r9.zzag("/delayPageLoaded", zzblo.zzp);
        r9.zzag("/instrument", zzblo.zzn);
        r9.zzag("/log", zzblo.zzg);
        r9.zzag("/click", new zzbkn(null, 0 == true ? 1 : 0));
        if (this.zza.zzb == null) goto L5;
        r9.zzN().zzE(true);
        r9.zzag("/open", new zzbmb(null, null, null, null, null));
    L7:
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(r9.getContext()) == false) goto L13;
        Map r0 = new HashMap();
        if (r9.zzD() == null) goto L11;
        r0 = r9.zzD().zzax;
    L11:
        r9.zzag("/logScionEvent", new zzblv(r9.getContext(), r0));
        return;
    L13:
        return;
    L5:
        r9.zzN().zzE(false);
        goto L7
    }

    private final void zzi(zzchd r2, zzccm r3) {
        if (this.zza.zza != null) goto L5;
    L7:
        r3.zzb();
        return;
    L5:
        if (r2.zzq() == null) goto L7;
        r2.zzq().zzs(this.zza.zza);
        goto L7
    }

    private static final void zzj(zzchd r2) {
        r2.zzag("/videoClicked", zzblo.zzh);
        r2.zzN().zzG(true);
        r2.zzag("/getNativeAdViewSignals", zzblo.zzs);
        r2.zzag("/getNativeClickMeta", zzblo.zzt);
    }

    public final com.google.common.util.concurrent.m zza(final JSONObject r4) {
        return zzgft.zzn(zzgft.zzn(zzgft.zzh(null), new zzdpf(this), this.zzb), new zzdpe(this, r4), this.zzb);
    }

    public final com.google.common.util.concurrent.m zzb(final String r10, final String r11, final zzfgt r12, final zzfgw r13, final com.google.android.gms.ads.internal.client.zzq r14) {
        return zzgft.zzn(zzgft.zzh(null), new zzdpd(this, r14, r12, r13, r10, r11), this.zzb);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(JSONObject r4, final zzchd r5) throws Exception {
        final zzccm r0 = zzccm.zza(r5);
        if (this.zza.zzb == null) goto L5;
        zzcix r1 = zzcix.zzd();
    L6:
        r5.zzaj(r1);
        r5.zzN().zzB(new zzdpg(this, r5, r0));
        r5.zzl("google.afma.nativeAds.renderVideo", r4);
        return r0;
    L5:
        r1 = zzcix.zze();
        goto L6
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(com.google.android.gms.ads.internal.client.zzq r26, zzfgt r27, zzfgw r28, String r29, String r30, Object r31) throws Exception {
        final zzchd r1 = this.zzc.zza(r26, r27, r28);
        final zzccm r2 = zzccm.zza(r1);
        if (this.zza.zzb == null) goto L5;
        zzh(r1);
        r1.zzaj(zzcix.zzd());
    L6:
        r1.zzN().zzB(new zzdph(this, r1, r2));
        r1.zzae(r29, r30, null);
        return r2;
    L5:
        zzdqv r10 = this.zzd.zzb();
        r1.zzN().zzR(r10, r10, r10, r10, r10, false, null, new com.google.android.gms.ads.internal.zzb(this.zze, null, null), null, null, this.zzh, this.zzg, this.zzf, null, r10, null, null, null, null);
        zzj(r1);
        goto L6
    }

    final /* synthetic */ com.google.common.util.concurrent.m zze(Object r4) throws Exception {
        zzchd r5 = this.zzc.zza(com.google.android.gms.ads.internal.client.zzq.zzc(), null, null);
        final zzccm r0 = zzccm.zza(r5);
        zzh(r5);
        r5.zzN().zzH(new zzdpi(r0));
        zzbeg r1 = zzbep.zzdM;
        r5.loadUrl((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1));
        return r0;
    }

    final /* synthetic */ void zzf(zzchd r3, zzccm r4, boolean r5, int r6, String r7, String r8) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdU)).booleanValue() == false) goto L9;
        if (r5 == false) goto L7;
        zzi(r3, r4);
        return;
    L7:
        r4.zzd(new zzelj(1, "Native Video WebView failed to load. Error code: " + r6 + ", Description: " + r7 + ", Failing URL: " + r8));
        return;
    L9:
        zzi(r3, r4);
    }

    final /* synthetic */ void zzg(zzchd r3, zzccm r4, boolean r5, int r6, String r7, String r8) {
        if (r5 == true) goto L4;
        r4.zzd(new zzelj(1, "Html video Web View failed to load. Error code: " + r6 + ", Description: " + r7 + ", Failing URL: " + r8));
        return;
    L4:
        if (this.zza.zza != null) goto L6;
    L8:
        r4.zzb();
        return;
    L6:
        if (r3.zzq() == null) goto L8;
        r3.zzq().zzs(this.zza.zza);
        goto L8
    }
}
