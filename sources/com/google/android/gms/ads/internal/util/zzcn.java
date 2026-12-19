package com.google.android.gms.ads.internal.util;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcn {
    private static final Map zza = null;
    private static List zzb;
    private static final Object zzc = null;

    static {
        zza = new HashMap();
        zzc = new Object();
    }

    public static List zza(String r13) {
        Object r0 = zzc;
        monitor-enter(r0);
        Map r1 = zza;     // Catch: Throwable -> L42
        if (r1.containsKey(r13) == false) goto L48;
        List r14 = (List) r1.get(r13);     // Catch: Throwable -> L42
        monitor-exit(r0);     // Catch: Throwable -> L42
        return r14;
    L48:
        monitor-enter(r0);     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
    L33:
        th = move-exception;
        throw th;     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
    L11:
        if (zzb == null) goto L14;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L33
        ArrayList r2 = new ArrayList();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        Iterator r3 = zzb.iterator();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
    L18:
        if (r3.hasNext() == false) goto L30;
        MediaCodecInfo r4 = (MediaCodecInfo) r3.next();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        if (r4.isEncoder() == true) goto L18;
        if (Arrays.asList(r4.getSupportedTypes()).contains(r13) == false) goto L18;
        HashMap r5 = new HashMap();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("codecName", r4.getName());     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        MediaCodecInfo.CodecCapabilities r6 = r4.getCapabilitiesForType(r13);     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        ArrayList r7 = new ArrayList();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        MediaCodecInfo.CodecProfileLevel[] r8 = r6.profileLevels;     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        int r9 = r8.length;     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        int r10 = 0;
    L24:
        if (r10 >= r9) goto L26;
        MediaCodecInfo.CodecProfileLevel r11 = r8[r10];     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r7.add(new Integer[]{Integer.valueOf(r11.profile), Integer.valueOf(r11.level)});     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r10 = r10 + 1;     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        goto L24
    L26:
        r5.put("profileLevels", r7);     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        MediaCodecInfo.VideoCapabilities r12 = r6.getVideoCapabilities();     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("bitRatesBps", zzb(r12.getBitrateRange()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("widthAlignment", Integer.valueOf(r12.getWidthAlignment()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("heightAlignment", Integer.valueOf(r12.getHeightAlignment()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("frameRates", zzb(r12.getSupportedFrameRates()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("widths", zzb(r12.getSupportedWidths()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        r5.put("heights", zzb(r12.getSupportedHeights()));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        if (Build.VERSION.SDK_INT < 23) goto L29;
        r5.put("instancesLimit", Integer.valueOf(a.a(r6)));     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
    L29:
        r2.add(r5);     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        goto L18
    L30:
        zza.put(r13, r2);     // Catch: LinkageError -> L36 Throwable -> L38 Throwable -> L42
        monitor-exit(r0);     // Catch: Throwable -> L42
        return r2;
    L14:
        zzb = Arrays.asList(new MediaCodecList(0).getCodecInfos());     // Catch: Throwable -> L33
    L38:
        e = move-exception;
        HashMap r15 = new HashMap();     // Catch: Throwable -> L42
        r15.put("error", e.getClass().getSimpleName());     // Catch: Throwable -> L42
        ArrayList r16 = new ArrayList();     // Catch: Throwable -> L42
        r16.add(r15);     // Catch: Throwable -> L42
        zza.put(r13, r16);     // Catch: Throwable -> L42
        monitor-exit(r0);     // Catch: Throwable -> L42
        return r16;
    L42:
        th = move-exception;
        throw th;
    }

    private static Integer[] zzb(Range r3) {
        return new Integer[]{(Integer) r3.getLower(), (Integer) r3.getUpper()};
    }
}
