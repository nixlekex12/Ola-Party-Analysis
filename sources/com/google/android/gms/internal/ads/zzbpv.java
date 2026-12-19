package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbpv implements zzbom, zzbpu {
    private final zzbpu zza;
    private final HashSet zzb;

    public zzbpv(zzbpu r1) {
        this.zza = r1;
        this.zzb = new HashSet();
    }

    @Override // com.google.android.gms.internal.ads.zzbom, com.google.android.gms.internal.ads.zzbox
    public final void zza(String r2) {
        this.zza.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbom, com.google.android.gms.internal.ads.zzbox
    public final /* synthetic */ void zzb(String r1, String r2) {
        zzbol.zzc(this, r1, r2);
    }

    public final void zzc() {
        Iterator r0 = this.zzb.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        AbstractMap.SimpleEntry r1 = (AbstractMap.SimpleEntry) r0.next();
        com.google.android.gms.ads.internal.util.zze.zza("Unregistering eventhandler: ".concat(String.valueOf(((zzblp) r1.getValue()).toString())));
        this.zza.zzr((String) r1.getKey(), (zzblp) r1.getValue());
        goto L4
    L6:
        this.zzb.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final /* synthetic */ void zzd(String r1, Map r2) {
        zzbol.zza(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbom, com.google.android.gms.internal.ads.zzbok
    public final /* synthetic */ void zze(String r1, JSONObject r2) {
        zzbol.zzb(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final /* synthetic */ void zzl(String r1, JSONObject r2) {
        zzbol.zzd(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zzq(String r2, zzblp r3) {
        this.zza.zzq(r2, r3);
        AbstractMap.SimpleEntry r0 = new AbstractMap.SimpleEntry(r2, r3);
        this.zzb.add(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zzr(String r2, zzblp r3) {
        this.zza.zzr(r2, r3);
        AbstractMap.SimpleEntry r0 = new AbstractMap.SimpleEntry(r2, r3);
        this.zzb.remove(r0);
    }
}
