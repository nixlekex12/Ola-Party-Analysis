package com.google.android.gms.internal.ads;

import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaep {
    public static int zza(byte[] r2) {
        int r0 = r2[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return (r2[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (r0 << 8);
    }

    public static int zzb(ByteBuffer r6) {
        byte r1 = 0;
        if ((r6.get(5) & 2) != 0) goto L5;
        int r4 = 0;
    L12:
        int r0 = (r6.get(r4 + 26) + 27) + r4;
        byte r2 = r6.get(r0);
        if ((r6.limit() - r0) <= 1) goto L16;
        r1 = r6.get(r0 + 1);
    L16:
        return (int) ((zzg(r2, r1) * 48000) / 1000000);
    L5:
        byte r3 = r6.get(26);
        int r5 = 28;
        int r7 = 0;
        int r8 = 28;
    L6:
        if (r7 >= r3) goto L8;
        r8 = r8 + r6.get(r7 + 27);
        r7 = r7 + 1;
        goto L6
    L8:
        byte r9 = r6.get(r8 + 26);
        int r10 = 0;
    L9:
        if (r10 >= r9) goto L11;
        r5 = r5 + r6.get((r8 + 27) + r10);
        r10 = r10 + 1;
        goto L9
    L11:
        r4 = r8 + r5;
        goto L12
    }

    public static int zzc(ByteBuffer r4) {
        byte r0 = 0;
        byte r1 = r4.get(0);
        if (r4.limit() <= 1) goto L6;
        r0 = r4.get(1);
    L6:
        return (int) ((zzg(r1, r0) * 48000) / 1000000);
    }

    public static long zzd(byte[] r4) {
        byte r0 = 0;
        byte r1 = r4[0];
        if (r4.length <= 1) goto L6;
        r0 = r4[1];
    L6:
        return zzg(r1, r0);
    }

    public static List zze(byte[] r4) {
        long r0 = zza(r4);
        ArrayList r2 = new ArrayList(3);
        r2.add(r4);
        r2.add(zzi(zzh(r0)));
        r2.add(zzi(zzh(3840)));
        return r2;
    }

    public static boolean zzf(long r2, long r4) {
        if ((r2 - r4) > (zzh(3840) / 1000)) goto L6;
        return true;
    L6:
        return false;
    }

    private static long zzg(byte r5, byte r6) {
        int r7 = r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r0 = r7 & 3;
        int r1 = 2;
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L8;
        if (r0 == 2) goto L8;
        r1 = r6 & Utf8.REPLACEMENT_BYTE;
    L8:
        int r8 = r7 >> 3;
        int r2 = r8 & 3;
        if (r8 < 16) goto L12;
        int r9 = 2500 << r2;
    L18:
        return ((long) r1) * ((long) r9);
    L12:
        if (r8 < 12) goto L14;
        r9 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << (r2 & 1);
        goto L18
    L14:
        if (r2 != 3) goto L16;
        r9 = 60000;
        goto L18
    L16:
        r9 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << r2;
        goto L18
    L7:
        r1 = 1;
        goto L8
    }

    private static long zzh(long r2) {
        return (r2 * 1000000000) / 48000;
    }

    private static byte[] zzi(long r2) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(r2).array();
    }
}
