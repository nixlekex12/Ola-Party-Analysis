package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdoj {
    private final zzgge zza;
    private final zzdow zzb;
    private final zzdpb zzc;

    public zzdoj(zzgge r1, zzdow r2, zzdpb r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final com.google.common.util.concurrent.m zza(final zzfhf r16, final zzfgt r17, final JSONObject r18) {
        Callable r2 = new zzdoh(this, r16, r17, r18);
        final com.google.common.util.concurrent.m r3 = this.zza.zzb(r2);
        final com.google.common.util.concurrent.m r4 = this.zzb.zzf(r18, "images");
        zzfgw r5 = r16.zzb.zzb;
        zzdow r6 = this.zzb;
        final com.google.common.util.concurrent.m r9 = r6.zzg(r18, "images", r17, r5);
        final com.google.common.util.concurrent.m r7 = r6.zze(r18, "secondary_image");
        final com.google.common.util.concurrent.m r8 = r6.zze(r18, "app_icon");
        final com.google.common.util.concurrent.m r10 = r6.zzd(r18, "attribution");
        zzfgw r0 = r16.zzb.zzb;
        final com.google.common.util.concurrent.m r11 = this.zzb.zzh(r18, r17, r0);
        final com.google.common.util.concurrent.m r12 = this.zzc.zza(r18, "custom_assets");
        if (r18.optBoolean("enable_omid") == true) goto L6;
    L4:
        com.google.common.util.concurrent.m r1 = zzgft.zzh(null);
    L5:
        final com.google.common.util.concurrent.m r13 = r1;
        ArrayList r14 = new ArrayList();
        r14.add(r3);
        r14.add(r4);
        r14.add(r9);
        r14.add(r7);
        r14.add(r8);
        r14.add(r10);
        r14.add(r11);
        r14.add(r12);
        zzbeg r15 = zzbep.zzfi;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).booleanValue() == true) goto L17;
        r14.add(r13);
    L17:
        return zzgft.zza(r14).zza(new zzdoi(this, r3, r4, r8, r7, r10, r18, r11, r9, r13, r12), this.zza);
    L6:
        JSONObject r19 = r18.optJSONObject("omid_settings");
        if (r19 == null) goto L4;
        final String r20 = r19.optString("omid_html");
        if (TextUtils.isEmpty(r20) == true) goto L4;
        final zzdow r110 = this.zzb;
        r1 = zzgft.zzn(zzgft.zzh(null), new zzdol(r110, r20), zzcci.zze);
        goto L5
    }
}
