package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdux {
    private final ConcurrentHashMap zza;
    private final zzccc zzb;
    private final zzfho zzc;
    private final String zzd;
    private final String zze;
    private final com.google.android.gms.ads.internal.zzj zzf;
    private final Bundle zzg;
    private final Context zzh;

    public zzdux(Context r4, zzdvh r5, zzccc r6, zzfho r7, String r8, String r9, com.google.android.gms.ads.internal.zzj r10) {
        this.zzg = new Bundle();
        ConcurrentHashMap r11 = r5.zzc();
        this.zza = r11;
        this.zzb = r6;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r9;
        this.zzf = r10;
        this.zzh = r4;
        r11.put("ad_format", r9.toUpperCase(Locale.ROOT));
        String r12 = "1";
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjz)).booleanValue() == false) goto L15;
        int r13 = r10.zzj();
        int r14 = r13 - 1;
        if (r13 == 0) goto L13;
        if (r14 == 0) goto L10;
        if (r14 == 1) goto L9;
        String r15 = "na";
    L11:
        r11.put("asv", r15);
        goto L15
    L9:
        r15 = "2";
        goto L11
    L10:
        r15 = "1";
        goto L11
    L13:
        throw null;
    L15:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcd)).booleanValue() == false) goto L25;
        Runtime r16 = Runtime.getRuntime();
        zzc("rt_f", String.valueOf(r16.freeMemory()));
        zzc("rt_m", String.valueOf(r16.maxMemory()));
        zzc("rt_t", String.valueOf(r16.totalMemory()));
        zzc("wv_c", String.valueOf(com.google.android.gms.ads.internal.zzu.zzo().zzb()));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcf)).booleanValue() == false) goto L25;
        ActivityManager.MemoryInfo r17 = com.google.android.gms.ads.internal.util.client.zzf.zzc(r4);
        if (r17 == null) goto L25;
        zzc("mem_avl", String.valueOf(r17.availMem));
        zzc("mem_tt", String.valueOf(r17.totalMem));
        if (true == r17.lowMemory) goto L23;
        r12 = "0";
    L23:
        zzc("low_m", r12);
    L25:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhj)).booleanValue() == true) goto L27;
        return;
    L27:
        int r18 = com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzf(r7) - 1;
        if (r18 != 0) goto L30;
        r11.put("request_id", r8);
        r11.put("scar", "false");
        return;
    L30:
        if (r18 != 1) goto L32;
        r11.put("request_id", r8);
        String r19 = "query_g";
    L39:
        r11.put("se", r19);
        r11.put("scar", "true");
        zzc("ragent", r7.zzd.zzp);
        zzc("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzc(r7.zzd)));
        return;
    L32:
        if (r18 != 2) goto L34;
        r19 = "r_adinfo";
        goto L39
    L34:
        if (r18 == 3) goto L36;
        r19 = "r_both";
        goto L39
    L36:
        r19 = "r_adstring";
        goto L39
    }

    public final Bundle zza() {
        return this.zzg;
    }

    public final Map zzb() {
        return this.zza;
    }

    public final void zzc(String r2, @Nullable String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        this.zza.put(r2, r3);
        return;
    }

    public final void zzd(zzfhf r4) {
        if (r4.zzb.zza.isEmpty() == true) goto L11;
        zzfgt r0 = (zzfgt) r4.zzb.zza.get(0);
        zzc("ad_format", zzfgt.zza(r0.zzb));
        if (r0.zzb != 6) goto L11;
        ConcurrentHashMap r1 = this.zza;
        if (true == this.zzb.zzm()) goto L9;
        String r2 = "0";
    L10:
        r1.put("as", r2);
        goto L11
    L9:
        r2 = "1";
    L11:
        zzc("gqi", r4.zzb.zzb.zzb);
    }

    public final void zze(Bundle r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.containsKey("cnt") == false) goto L8;
        zzc("network_coarse", Integer.toString(r3.getInt("cnt")));
    L8:
        if (r3.containsKey("gnt") == false) goto L11;
        zzc("network_fine", Integer.toString(r3.getInt("gnt")));
        return;
    }
}
