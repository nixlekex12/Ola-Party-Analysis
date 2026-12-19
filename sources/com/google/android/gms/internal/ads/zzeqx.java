package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqx implements zzexw {
    private final zzexw zza;
    private final zzfho zzb;
    private final Context zzc;
    private final zzcby zzd;

    public zzeqx(zzesu r1, zzfho r2, Context r3, zzcby r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 7;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        return zzgft.zzm(this.zza.zzb(), new zzeqw(this), zzcci.zzf);
    }

    final /* synthetic */ zzeqy zzc(zzeyb r17) {
        com.google.android.gms.ads.internal.client.zzq r3 = this.zzb.zze;
        com.google.android.gms.ads.internal.client.zzq[] r1 = r3.zzg;
        if (r1 != null) goto L5;
        String r9 = r3.zza;
        boolean r10 = r3.zzi;
    L19:
        Resources r2 = this.zzc.getResources();
        if (r2 == null) goto L24;
        DisplayMetrics r4 = r2.getDisplayMetrics();
        if (r4 == null) goto L24;
        zzcby r5 = this.zzd;
        float r7 = r4.density;
        int r8 = r4.widthPixels;
        int r6 = r4.heightPixels;
        String r11 = r5.zzi().zzm();
    L25:
        StringBuilder r12 = new StringBuilder();
        com.google.android.gms.ads.internal.client.zzq[] r13 = r3.zzg;
        if (r13 == null) goto L57;
        int r14 = 0;
        boolean r15 = false;
    L29:
        if (r14 >= r13.length) goto L50;
        com.google.android.gms.ads.internal.client.zzq r16 = r13[r14];
        if (r16.zzi == false) goto L34;
        r15 = true;
    L49:
        r14 = r14 + 1;
        goto L29
    L34:
        if (r12.length() == 0) goto L36;
        r12.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L36:
        int r18 = r16.zze;
        if (r18 == (-1)) goto L39;
    L42:
        r12.append(r18);
        r12.append("x");
        int r19 = r16.zzb;
        if (r19 == (-2)) goto L45;
    L48:
        r12.append(r19);
        goto L49
    L45:
        if (r7 == 0.0f) goto L47;
        r19 = (int) (r16.zzc / r7);
        goto L48
    L47:
        r19 = -2;
        goto L48
    L39:
        if (r7 == 0.0f) goto L41;
        r18 = (int) (r16.zzf / r7);
        goto L42
    L41:
        r18 = -1;
        goto L42
    L50:
        if (r15 == false) goto L57;
        if (r12.length() == 0) goto L54;
        int r20 = 0;
        r12.insert(0, HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L55:
        r12.insert(r20, "320x50");
        goto L57
    L54:
        r20 = 0;
    L57:
        return new zzeqy(r3, r9, r10, r12.toString(), r7, r8, r6, r11, this.zzb.zzq);
    L24:
        r11 = null;
        r6 = 0;
        r7 = 0.0f;
        r8 = 0;
        goto L25
    L5:
        r9 = null;
        int r21 = 0;
        boolean r22 = false;
        boolean r23 = false;
        r10 = false;
    L7:
        if (r21 >= r1.length) goto L19;
        com.google.android.gms.ads.internal.client.zzq r110 = r1[r21];
        boolean r111 = r110.zzi;
        if (r111 == true) goto L12;
        if (r22 == true) goto L12;
        r9 = r110.zza;
        r22 = true;
    L12:
        if (r111 == false) goto L16;
        if (r23 == true) goto L15;
        r23 = true;
        r10 = true;
        goto L16
    L15:
        r23 = true;
    L16:
        if (r22 == false) goto L18;
        if (r23 == true) goto L19;
    L18:
        r21 = r21 + 1;
        goto L7
    }
}
