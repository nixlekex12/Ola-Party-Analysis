package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbeh {
    private final List zza;
    private final List zzb;
    private final List zzc;

    public zzbeh() {
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    public final List zza() {
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zzb.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        zzbeg r2 = (zzbeg) r1.next();
        String r3 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2);
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r0.add(r3);
        goto L4
    L8:
        r0.addAll(zzbeq.zza());
        return r0;
    }

    public final List zzb() {
        List r0 = zza();
        Iterator r1 = this.zzc.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        zzbeg r2 = (zzbeg) r1.next();
        String r3 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2);
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r0.add(r3);
        goto L4
    L8:
        r0.addAll(zzbeq.zzb());
        return r0;
    }

    public final void zzc(zzbeg r2) {
        this.zzb.add(r2);
    }

    public final void zzd(zzbeg r2) {
        this.zza.add(r2);
    }

    public final void zze(SharedPreferences.Editor r4, int r5, JSONObject r6) {
        Iterator r7 = this.zza.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        zzbeg r0 = (zzbeg) r7.next();
        if (r0.zze() != 1) goto L4;
        r0.zzd(r4, r0.zza(r6));
        goto L4
    L8:
        if (r6 == null) goto L11;
        r4.putString("flag_configuration", r6.toString());
        return;
    L11:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Flag Json is null.");
    }
}
