package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.PriorityQueue;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbw {
    @VisibleForTesting
    static long zza(long r6, int r8) {
        if (r8 != 1) goto L5;
        return r6;
    L5:
        int r3 = r8 >> 1;
        long r1 = (r6 * r6) % 1073807359;
        if ((r8 & 1) != 0) goto L10;
        long r7 = zza(r1, r3);
    L9:
        return r7 % 1073807359;
    L10:
        r7 = r6 * (zza(r1, r3) % 1073807359);
        goto L9
    }

    @VisibleForTesting
    static String zzb(String[] r2, int r3, int r4) {
        int r5 = r4 + r3;
        if (r2.length >= r5) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to construct shingle");
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
    L7:
        int r1 = r5 - 1;
        if (r3 >= r1) goto L10;
        r0.append(r2[r3]);
        r0.append(' ');
        r3 = r3 + 1;
        goto L7
    L10:
        r0.append(r2[r1]);
        return r0.toString();
    }

    public static void zzc(String[] r17, int r18, int r19, PriorityQueue r20) {
        int r4 = r17.length;
        if (r4 >= 6) goto L6;
        zzd(r18, zze(r17, 0, r4), zzb(r17, 0, r4), r4, r20);
        return;
    L6:
        long r3 = zze(r17, 0, 6);
        zzd(r18, r3, zzb(r17, 0, 6), 6, r20);
        int r1 = 1;
    L7:
        int r9 = r17.length;
        if (r1 >= (r9 - 5)) goto L10;
        long r7 = zzbbs.zza(r17[r1 - 1]);
        long r5 = zzbbs.zza(r17[r1 + 5]);
        String r12 = zzb(r17, r1, 6);
        r3 = ((((((r3 + 1073807359) - ((zza(16785407, 5) * ((r7 + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((r5 + 2147483647L) % 1073807359)) % 1073807359;
        zzd(r18, r3, r12, r9, r20);
        r1 = r1 + 1;
        goto L7
    }

    @VisibleForTesting
    static void zzd(int r2, long r3, String r5, int r6, PriorityQueue r7) {
        zzbbv r0 = new zzbbv(r3, r5, r6);
        if (r7.size() != r2) goto L9;
        if (((zzbbv) r7.peek()).zzc <= r0.zzc) goto L7;
        return;
    L7:
        if (((zzbbv) r7.peek()).zza <= r0.zza) goto L9;
        return;
    L9:
        if (r7.contains(r0) == true) goto L18;
        r7.add(r0);
        if (r7.size() <= r2) goto L17;
        r7.poll();
        return;
    L17:
        return;
    }

    private static long zze(String[] r8, int r9, int r10) {
        long r0 = (((long) zzbbs.zza(r8[0])) + 2147483647L) % 1073807359;
        int r11 = 1;
    L3:
        if (r11 >= r10) goto L5;
        r0 = (((r0 * 16785407) % 1073807359) + ((((long) zzbbs.zza(r8[r11])) + 2147483647L) % 1073807359)) % 1073807359;
        r11 = r11 + 1;
        goto L3
    L5:
        return r0;
    }
}
