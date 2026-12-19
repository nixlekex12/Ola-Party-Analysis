package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzavp extends zzavn {
    public String zza;
    public long zzb;
    public String zzc;
    public String zzd;
    public String zze;

    public zzavp() {
        this.zza = "E";
        this.zzb = -1;
        this.zzc = "E";
        this.zzd = "E";
        this.zze = "E";
    }

    public zzavp(String r6) {
        String r0 = "E";
        this.zza = "E";
        long r1 = -1;
        this.zzb = -1;
        this.zzc = "E";
        this.zzd = "E";
        this.zze = "E";
        HashMap r7 = zzavn.zza(r6);
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.get(0) != null) goto L7;
        String r3 = "E";
    L8:
        this.zza = r3;
        if (r7.get(1) == null) goto L12;
        r1 = ((Long) r7.get(1)).longValue();
    L12:
        this.zzb = r1;
        if (r7.get(2) != null) goto L15;
        String r2 = "E";
    L16:
        this.zzc = r2;
        if (r7.get(3) != null) goto L19;
        String r4 = "E";
    L20:
        this.zzd = r4;
        if (r7.get(4) == null) goto L24;
        r0 = (String) r7.get(4);
    L24:
        this.zze = r0;
        return;
    L19:
        r4 = (String) r7.get(3);
        goto L20
    L15:
        r2 = (String) r7.get(2);
        goto L16
    L7:
        r3 = (String) r7.get(0);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    protected final HashMap zzb() {
        HashMap r0 = new HashMap();
        r0.put(0, this.zza);
        r0.put(4, this.zze);
        r0.put(3, this.zzd);
        r0.put(2, this.zzc);
        r0.put(1, Long.valueOf(this.zzb));
        return r0;
    }
}
