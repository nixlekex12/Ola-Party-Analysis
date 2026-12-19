package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbki implements zzblp {
    public zzbki() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r9, Map r10) {
        zzchd r11 = (zzchd) r9;
        String r0 = (String) r10.get("action");
        if ("tick".equals(r0) == false) goto L22;
        String r1 = (String) r10.get("label");
        String r2 = (String) r10.get("start_label");
        String r12 = (String) r10.get("timestamp");
        if (TextUtils.isEmpty(r1) == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No label given for CSI tick.");
        return;
    L9:
        if (TextUtils.isEmpty(r12) == false) goto L41;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No timestamp given for CSI tick.");
        return;
    L41:
        long r3 = Long.parseLong(r12);     // Catch: NumberFormatException -> L18
        long r4 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: NumberFormatException -> L18
        long r6 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() + (r3 - r4);
        if (true != TextUtils.isEmpty(r2)) goto L16;
        r2 = "native:view_load";
    L16:
        r11.zzm().zzc(r1, r2, r6);
        return;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Malformed timestamp for CSI tick.", e);
        return;
    L22:
        if ("experiment".equals(r0) == false) goto L30;
        String r13 = (String) r10.get("value");
        if (TextUtils.isEmpty(r13) == false) goto L27;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No value given for CSI experiment.");
        return;
    L27:
        r11.zzm().zza().zzd("e", r13);
        return;
    L30:
        if ("extra".equals(r0) == false) goto L43;
        String r5 = (String) r10.get("name");
        String r14 = (String) r10.get("value");
        if (TextUtils.isEmpty(r14) == false) goto L36;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No value given for CSI extra.");
        return;
    L36:
        if (TextUtils.isEmpty(r5) == false) goto L39;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No name given for CSI extra.");
        return;
    L39:
        r11.zzm().zza().zzd(r5, r14);
        return;
    }
}
