package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zztq {
    @DoNotInline
    public static int zza(MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        List r7 = a2.a(r3);
        if (r7 != null) goto L5;
    L36:
        return 0;
    L5:
        if (r7.isEmpty() == true) goto L36;
        int r8 = zzb(r7, new MediaCodecInfo$VideoCapabilities$PerformancePoint(r4, r5, (int) r6));
        boolean r9 = true;
        if (r8 == 1) goto L10;
    L35:
        return r8;
    L10:
        if (zztr.zzb() != null) goto L35;
        if (zzgd.zza < 35) goto L37;
    L13:
        r9 = false;
    L32:
        zztr.zzc(Boolean.valueOf(r9));
        if (zztr.zzb().booleanValue() == false) goto L35;
        return 0;
    L37:
        zzal r10 = new zzal();     // Catch: zzud -> L31
        r10.zzX("video/avc");     // Catch: zzud -> L31
        zzan r11 = r10.zzad();     // Catch: zzud -> L31
        if (r11.zzn == null) goto L32;
        List r12 = zzuj.zzf(zztx.zza, r11, false, false);     // Catch: zzud -> L31
        int r13 = 0;
    L18:
        if (r13 >= r12.size()) goto L32;
        if (((zztp) r12.get(r13)).zzd == null) goto L30;
        if (((zztp) r12.get(r13)).zzd.getVideoCapabilities() == null) goto L30;
        List r14 = a2.a(((zztp) r12.get(r13)).zzd.getVideoCapabilities());     // Catch: zzud -> L31
        if (r14 == null) goto L30;
        if (r14.isEmpty() == true) goto L30;
        if (zzb(r14, new MediaCodecInfo$VideoCapabilities$PerformancePoint(1280, 720, 60)) != 1) goto L13;
    L30:
        r13 = r13 + 1;
        goto L18
    }

    private static int zzb(List r2, MediaCodecInfo$VideoCapabilities$PerformancePoint r3) {
        int r0 = 0;
    L4:
        if (r0 >= r2.size()) goto L10;
        if (z1.a((MediaCodecInfo$VideoCapabilities$PerformancePoint) r2.get(r0), r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return 2;
    L10:
        return 1;
    }
}
