package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zznw;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: classes3.dex */
final class zzik implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzim zze;

    zzik(zzim r1, boolean r2, Uri r3, String r4, String r5) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzim r2 = this.zze;
        boolean r0 = this.zza;
        Uri r3 = this.zzb;
        String r4 = this.zzc;
        String r5 = this.zzd;
        r2.zza.zzg();
        zzlp r6 = r2.zza.zzs.zzv();     // Catch: RuntimeException -> L70
        zznw.zzc();     // Catch: RuntimeException -> L70
        zzaf r7 = r2.zza.zzs.zzf();     // Catch: RuntimeException -> L70
        zzek r8 = zzel.zzav;     // Catch: RuntimeException -> L70
        boolean r9 = r7.zzs(null, r8);     // Catch: RuntimeException -> L70
        zznw.zzc();     // Catch: RuntimeException -> L70
        zzaf r10 = r2.zza.zzs.zzf();     // Catch: RuntimeException -> L70
        zzek r11 = zzel.zzaw;     // Catch: RuntimeException -> L70
        boolean r12 = r10.zzs(null, r11);     // Catch: RuntimeException -> L70
        if (TextUtils.isEmpty(r5) == false) goto L8;
    L6:
        Bundle r13 = null;
    L30:
        if (r0 == false) goto L40;
        zzlp r1 = r2.zza.zzs.zzv();     // Catch: RuntimeException -> L70
        zznw.zzc();     // Catch: RuntimeException -> L70
        boolean r14 = r2.zza.zzs.zzf().zzs(null, r8);     // Catch: RuntimeException -> L70
        zznw.zzc();     // Catch: RuntimeException -> L70
        Bundle r15 = r1.zzs(r3, r14, r2.zza.zzs.zzf().zzs(null, r11));     // Catch: RuntimeException -> L70
        if (r15 == null) goto L40;
        r15.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: RuntimeException -> L70
        if (r15.containsKey("gclid") == true) goto L39;
        if (r13 == null) goto L39;
        if (r13.containsKey("gclid") == false) goto L39;
        r15.putString("_cer", String.format("gclid=%s", new Object[]{r13.getString("gclid")}));     // Catch: RuntimeException -> L70
    L39:
        String r16 = r4;
        r2.zza.zzH(r16, "_cmp", r15);     // Catch: RuntimeException -> L70
        r2.zza.zzb.zza(r16, r15);     // Catch: RuntimeException -> L70
    L42:
        if (TextUtils.isEmpty(r5) == true) goto L74;
        r2.zza.zzs.zzaz().zzc().zzb("Activity created with referrer", r5);     // Catch: RuntimeException -> L70
        if (r2.zza.zzs.zzf().zzs(null, zzel.zzZ) == false) goto L53;
        if (r13 == null) goto L49;
        r2.zza.zzH(r16, "_cmp", r13);     // Catch: RuntimeException -> L70
        r2.zza.zzb.zza(r16, r13);     // Catch: RuntimeException -> L70
    L50:
        r2.zza.zzY("auto", "_ldl", null, true);     // Catch: RuntimeException -> L70
        return;
    L49:
        r2.zza.zzs.zzaz().zzc().zzb("Referrer does not contain valid parameters", r5);     // Catch: RuntimeException -> L70
        goto L50
    L53:
        if (r5.contains("gclid") == true) goto L55;
    L68:
        r2.zza.zzs.zzaz().zzc().zza("Activity created with data 'referrer' without required params");     // Catch: RuntimeException -> L70
        return;
    L55:
        if (r5.contains("utm_campaign") == true) goto L65;
        if (r5.contains("utm_source") == true) goto L65;
        if (r5.contains("utm_medium") == true) goto L65;
        if (r5.contains("utm_term") == true) goto L65;
        if (r5.contains("utm_content") == false) goto L68;
    L65:
        if (TextUtils.isEmpty(r5) == true) goto L75;
        r2.zza.zzY("auto", "_ldl", r5, true);     // Catch: RuntimeException -> L70
        return;
    L75:
        return;
    L74:
        return;
    L40:
        r16 = r4;
        goto L42
    L8:
        if (r5.contains("gclid") == false) goto L10;
    L26:
        r13 = r6.zzs(Uri.parse("https://google.com/search?".concat(r5)), r9, r12);     // Catch: RuntimeException -> L70
        if (r13 == null) goto L30;
        r13.putString("_cis", "referrer");     // Catch: RuntimeException -> L70
        goto L30
    L10:
        if (r5.contains("utm_campaign") == true) goto L26;
        if (r5.contains("utm_source") == true) goto L26;
        if (r5.contains("utm_medium") == true) goto L26;
        if (r9 == true) goto L17;
    L20:
        if (r12 == true) goto L22;
    L25:
        r6.zzs.zzaz().zzc().zza("Activity created with data 'referrer' without required params");     // Catch: RuntimeException -> L70
        goto L6
    L22:
        if (r5.contains("srsltid") == false) goto L25;
        r12 = true;
        goto L26
    L17:
        if (r5.contains("utm_id") == true) goto L26;
        if (r5.contains("dclid") == true) goto L26;
    L70:
        e = move-exception;
        r2.zza.zzs.zzaz().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
    }
}
