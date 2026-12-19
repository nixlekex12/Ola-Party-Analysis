package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdm {
    private static final OutputStream zza = null;

    static {
        zza = new zzgdk();
    }

    public static InputStream zza(InputStream r1, long r2) {
        return new zzgdl(r1, r2);
    }

    public static byte[] zzb(InputStream r9) throws IOException {
        r9.getClass();
        ArrayDeque r0 = new ArrayDeque(20);
        int r4 = Integer.highestOneBit(0);
        int r1 = Math.min(Segment.SIZE, Math.max(TJ.FLAG_FORCESSE3, r4 + r4));
        int r2 = 0;
    L4:
        if (r2 >= 2147483639) goto L17;
        int r5 = Math.min(r1, 2147483639 - r2);
        byte[] r6 = new byte[r5];
        r0.add(r6);
        int r7 = 0;
    L6:
        if (r7 >= r5) goto L12;
        int r8 = r9.read(r6, r7, r5 - r7);
        if (r8 == (-1)) goto L27;
        r7 = r7 + r8;
        r2 = r2 + r8;
        goto L6
    L27:
        return zzc(r0, r2);
    L12:
        if (r1 >= 4096) goto L14;
        int r10 = 4;
    L15:
        r1 = zzgea.zze(((long) r1) * ((long) r10));
        goto L4
    L14:
        r10 = 2;
        goto L15
    L17:
        if (r9.read() != (-1)) goto L21;
        return zzc(r0, 2147483639);
    L21:
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] zzc(Queue r6, int r7) {
        if (r6.isEmpty() == true) goto L5;
        byte[] r0 = (byte[]) r6.remove();
        int r2 = r0.length;
        if (r2 != r7) goto L9;
        return r0;
    L9:
        byte[] r1 = Arrays.copyOf(r0, r7);
        int r3 = r7 - r2;
    L10:
        if (r3 <= 0) goto L12;
        byte[] r4 = (byte[]) r6.remove();
        int r5 = Math.min(r3, r4.length);
        System.arraycopy(r4, 0, r1, r7 - r3, r5);
        r3 = r3 - r5;
        goto L10
    L12:
        return r1;
    L5:
        return new byte[0];
    }
}
