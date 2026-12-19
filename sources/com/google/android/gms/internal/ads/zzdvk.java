package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.ads.nonagon.util.logging.csi.CsiUrlBuilder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class zzdvk {
    protected final String zza;
    protected final Map zzb;
    protected final Context zzc;
    protected final Executor zzd;
    protected final com.google.android.gms.ads.internal.util.client.zzr zze;
    protected final boolean zzf;
    private final CsiUrlBuilder zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final AtomicBoolean zzj;
    private final AtomicReference zzk;

    protected zzdvk(Executor r3, com.google.android.gms.ads.internal.util.client.zzr r4, CsiUrlBuilder r5, Context r6) {
        this.zza = (String) zzbge.zzb.zze();
        this.zzb = new HashMap();
        this.zzj = new AtomicBoolean();
        this.zzk = new AtomicReference(new Bundle());
        this.zzd = r3;
        this.zze = r4;
        zzbeg r7 = zzbep.zzbY;
        this.zzf = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue();
        this.zzg = r5;
        zzbeg r8 = zzbep.zzcb;
        this.zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue();
        zzbeg r9 = zzbep.zzhk;
        this.zzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue();
        this.zzc = r6;
    }

    private final void zza(Map r5, boolean r6) {
        if (r5.isEmpty() == false) goto L5;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Empty paramMap.");
        return;
    L5:
        if (r5.isEmpty() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Empty or null paramMap.");
    L14:
        final String r0 = this.zzg.generateUrl(r5);
        com.google.android.gms.ads.internal.util.zze.zza(r0);
        boolean r7 = Boolean.parseBoolean((String) r5.get("scar"));
        if (this.zzf == false) goto L28;
        if (r6 == true) goto L18;
    L19:
        if (r7 == true) goto L21;
    L23:
        this.zzd.execute(new zzdvi(this, r0));
        return;
    L21:
        if (this.zzi == true) goto L23;
        return;
    L18:
        if (this.zzh == true) goto L19;
        return;
    L28:
        return;
    L8:
        if (this.zzj.getAndSet(true) == true) goto L10;
        zzbeg r1 = zzbep.zzkz;
        final String r2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
        Bundle r3 = com.google.android.gms.ads.internal.util.zzad.zza(this.zzc, r2, new zzdvj(this, r2));
        this.zzk.set(r3);
    L10:
        Bundle r4 = (Bundle) this.zzk.get();
        Iterator<String> r8 = r4.keySet().iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        String r9 = r8.next();
        r5.put(r9, String.valueOf(r4.get(r9)));
        goto L12
    }

    protected final String zzb(Map r2) {
        return this.zzg.generateUrl(r2);
    }

    public final ConcurrentHashMap zzc() {
        return new ConcurrentHashMap(this.zzb);
    }

    final /* synthetic */ void zzd(String r1, SharedPreferences r2, String r3) {
        Context r4 = this.zzc;
        this.zzk.set(com.google.android.gms.ads.internal.util.zzad.zzb(r4, r1));
    }

    public final void zze(Map r2) {
        zza(r2, true);
    }

    public final void zzf(Map r2) {
        zza(r2, false);
    }
}
