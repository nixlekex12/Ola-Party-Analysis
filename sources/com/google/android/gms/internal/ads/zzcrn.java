package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrn {
    private final zzdvc zza;
    private final zzfhf zzb;

    zzcrn(zzdvc r1, zzfhf r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(long r4, int r6) {
        zzdvb r0 = this.zza.zza();
        r0.zzd(this.zzb.zzb.zzb);
        r0.zzb("action", "ad_closed");
        r0.zzb("show_time", String.valueOf(r4));
        r0.zzb("ad_format", "app_open_ad");
        int r7 = r6 - 1;
        if (r7 != 0) goto L5;
        String r5 = "h";
    L18:
        r0.zzb("acr", r5);
        r0.zzf();
        return;
    L5:
        if (r7 != 1) goto L7;
        r5 = "bb";
        goto L18
    L7:
        if (r7 != 2) goto L9;
        r5 = "cc";
        goto L18
    L9:
        if (r7 != 3) goto L11;
        r5 = "cb";
        goto L18
    L11:
        if (r7 == 4) goto L13;
        r5 = "u";
        goto L18
    L13:
        r5 = "ac";
        goto L18
    }
}
