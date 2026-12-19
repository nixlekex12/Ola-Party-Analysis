package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdnf {
    private final zzdsd zza;
    private final zzdqs zzb;
    private final zzcrk zzc;
    private final zzdmb zzd;

    public zzdnf(zzdsd r1, zzdqs r2, zzcrk r3, zzdmb r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zza() throws zzchp {
        zzchd r0 = this.zza.zza(com.google.android.gms.ads.internal.client.zzq.zzc(), null, null);
        ((View) r0).setVisibility(8);
        r0.zzag("/sendMessageToSdk", new zzdna(this));
        r0.zzag("/adMuted", new zzdnb(this));
        WeakReference r1 = new WeakReference(r0);
        zzblp r2 = new zzdnc(this);
        this.zzb.zzm(r1, "/loadHtml", r2);
        WeakReference r3 = new WeakReference(r0);
        zzblp r4 = new zzdnd(this);
        this.zzb.zzm(r3, "/showOverlay", r4);
        WeakReference r5 = new WeakReference(r0);
        zzblp r6 = new zzdne(this);
        this.zzb.zzm(r5, "/hideOverlay", r6);
        return (View) r0;
    }

    final /* synthetic */ void zzb(zzchd r2, Map r3) {
        this.zzb.zzj("sendMessageToNativeJs", r3);
    }

    final /* synthetic */ void zzc(zzchd r1, Map r2) {
        this.zzd.zzg();
    }

    final /* synthetic */ void zzd(Map r1, boolean r2, int r3, String r4, String r5) {
        HashMap r6 = new HashMap();
        r6.put("messageType", "htmlLoaded");
        r6.put("id", (String) r1.get("id"));
        this.zzb.zzj("sendMessageToNativeJs", r6);
    }

    final /* synthetic */ void zze(zzchd r1, Map r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Showing native ads overlay.");
        r1.zzF().setVisibility(0);
        this.zzc.zze(true);
    }

    final /* synthetic */ void zzf(zzchd r1, Map r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Hiding native ads overlay.");
        r1.zzF().setVisibility(8);
        this.zzc.zze(false);
    }
}
