package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaql {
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

    private static Pair zzf(RandomAccessFile r8, int r9) throws IOException {
        long r0 = r8.length();
        if (r0 < 22) goto L25;
        ByteBuffer r10 = ByteBuffer.allocate(((int) Math.min(r9, (-22) + r0)) + 22);
        r10.order(ByteOrder.LITTLE_ENDIAN);
        long r1 = r0 - ((long) r10.capacity());
        r8.seek(r1);
        r8.readFully(r10.array(), r10.arrayOffset(), r10.capacity());
        zzg(r10);
        int r11 = r10.capacity();
        if (r11 >= 22) goto L8;
    L7:
        int r5 = -1;
    L16:
        if (r5 == (-1)) goto L19;
        r10.position(r5);
        ByteBuffer r12 = r10.slice();
        r12.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(r12, Long.valueOf(r1 + ((long) r5)));
    L19:
        return null;
    L8:
        int r13 = r11 - 22;
        int r2 = Math.min(r13, 65535);
        int r4 = 0;
    L9:
        if (r4 >= r2) goto L7;
        r5 = r13 - r4;
        if (r10.getInt(r5) != 101010256) goto L15;
        if (((char) r10.getShort(r5 + 20)) == r4) goto L16;
    L15:
        r4 = r4 + 1;
        goto L9
    L25:
        return null;
    }

    private static void zzg(ByteBuffer r1) {
        if (r1.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
