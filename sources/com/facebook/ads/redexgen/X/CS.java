package com.facebook.ads.redexgen.X;

import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class CS {
    public static CR A00(int r18, long[] r19, int[] r20, long r21) {
        int chunkSamplesRemaining = Segment.SIZE / r18;
        int r3 = 0;
        int rechunkedSampleCount = r20.length;
        int maxSampleCount = 0;
    L3:
        if (maxSampleCount >= rechunkedSampleCount) goto L5;
        r3 = r3 + IF.A04(r20[maxSampleCount], chunkSamplesRemaining);
        maxSampleCount = maxSampleCount + 1;
        goto L3
    L5:
        long[] r11 = new long[r3];
        int[] r12 = new int[r3];
        int originalSampleIndex = 0;
        long[] timestamps = new long[r3];
        int[] flags = new int[r3];
        int r4 = 0;
        int bufferSampleCount = 0;
        int r5 = 0;
    L7:
        if (r5 >= r20.length) goto L13;
        int rechunkedSampleCount2 = r20[r5];
        long r8 = r19[r5];
    L9:
        if (rechunkedSampleCount2 <= 0) goto L11;
        int r7 = Math.min(chunkSamplesRemaining, rechunkedSampleCount2);
        r11[bufferSampleCount] = r8;
        r12[bufferSampleCount] = r18 * r7;
        originalSampleIndex = Math.max(originalSampleIndex, r12[bufferSampleCount]);
        timestamps[bufferSampleCount] = ((long) r4) * r21;
        flags[bufferSampleCount] = 1;
        r8 = r8 + ((long) r12[bufferSampleCount]);
        r4 = r4 + r7;
        rechunkedSampleCount2 = rechunkedSampleCount2 - r7;
        bufferSampleCount = bufferSampleCount + 1;
        goto L9
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        return new CR(r11, r12, originalSampleIndex, timestamps, flags, r21 * ((long) r4), null);
    }
}
