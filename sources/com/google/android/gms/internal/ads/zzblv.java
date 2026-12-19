package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzblv implements zzblp {
    private final Context zza;
    private final Map zzb;

    public zzblv(Context r1, Map r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r7, Map r8) {
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(this.zza) == true) goto L5;
        return;
    L5:
        String r9 = (String) r8.get("eventName");
        String r10 = (String) r8.get("eventId");
        int r0 = r9.hashCode();
        if (r0 == 94399) goto L19;
        if (r0 == 94401) goto L16;
        if (r0 == 94407) goto L13;
    L21:
        byte r11 = -1;
    L22:
        if (r11 == 0) goto L31;
        if (r11 == 1) goto L29;
        if (r11 == 2) goto L27;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("logScionEvent gmsg contained unsupported eventName");
        return;
    L27:
        Context r12 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzn().zzh(r12, r10);
        return;
    L29:
        Context r13 = this.zza;
        Map r1 = this.zzb;
        com.google.android.gms.ads.internal.zzu.zzn().zzk(r13, r10, (Map) r1.get("_ai"));
        return;
    L31:
        Context r14 = this.zza;
        Map r2 = this.zzb;
        com.google.android.gms.ads.internal.zzu.zzn().zzj(r14, r10, (Map) r2.get("_ac"));
        return;
    L13:
        if (r9.equals("_ai") == false) goto L21;
        r11 = 1;
        goto L22
    L16:
        if (r9.equals("_ac") == false) goto L21;
        r11 = 0;
        goto L22
    L19:
        if (r9.equals("_aa") == false) goto L21;
        r11 = 2;
        goto L22
    }
}
