package com.google.android.play.core.splitinstall.internal;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    public static long zza(ByteBuffer r2) {
        zzg(r2);
        return zze(r2, r2.position() + 16);
    }

    public static long zzb(ByteBuffer r2) {
        zzg(r2);
        return zze(r2, r2.position() + 12);
    }

    static Pair zzc(RandomAccessFile r5) throws IOException {
        if (r5.length() >= 22) goto L6;
        return null;
    L6:
        Pair r0 = zzf(r5, 0);
        if (r0 == null) goto L10;
        return r0;
    L10:
        return zzf(r5, 65535);
    }

    public static void zzd(ByteBuffer r4, long r5) {
        zzg(r4);
        int r0 = r4.position() + 16;
        if (r5 < 0) goto L9;
        if (r5 > 4294967295L) goto L9;
        r4.putInt(r4.position() + r0, (int) r5);
        return;
    L9:
        throw new IllegalArgumentException("uint32 value of out range: " + r5);
    }

    private static long zze(ByteBuffer r2, int r3) {
        return ((long) r2.getInt(r3)) & 4294967295L;
    }

    private static Pair zzf(RandomAccessFile r9, int r10) throws IOException {
        long r0 = r9.length();
        if (r0 >= 22) goto L5;
        return null;
    L5:
        ByteBuffer r11 = ByteBuffer.allocate(((int) Math.min(r10, (-22) + r0)) + 22);
        r11.order(ByteOrder.LITTLE_ENDIAN);
        long r1 = r0 - ((long) r11.capacity());
        r9.seek(r1);
        r9.readFully(r11.array(), r11.arrayOffset(), r11.capacity());
        zzg(r11);
        int r12 = r11.capacity();
        if (r12 >= 22) goto L8;
    L7:
        int r6 = -1;
    L16:
        if (r6 != (-1)) goto L18;
        return null;
    L18:
        r11.position(r6);
        ByteBuffer r13 = r11.slice();
        r13.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(r13, Long.valueOf(r1 + ((long) r6)));
    L8:
        int r14 = r12 - 22;
        int r3 = Math.min(r14, 65535);
        int r5 = 0;
    L9:
        if (r5 >= r3) goto L7;
        r6 = r14 - r5;
        if (r11.getInt(r6) != 101010256) goto L15;
        if (((char) r11.getShort(r6 + 20)) == r5) goto L16;
    L15:
        r5 = r5 + 1;
        goto L9
    }

    private static void zzg(ByteBuffer r1) {
        if (r1.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
