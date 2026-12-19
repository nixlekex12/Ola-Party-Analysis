package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class W6 extends AbstractC3320Gj {
    public static String[] A01;
    public C3315Ge A00;

    public abstract Pair<AB[], InterfaceC3317Gg[]> A0V(C3315Ge r1, int[][][] r2, int[] r3) throws C31519c;

    static {
        A01 = new String[]{"JXADnguvwbjBsYgslHoSHgr2xxMnawNn", "", "jNEAQ3UZ70aM1hHDYV2CS20ieNSkmYbb", "bnkACY5tQbsoiCdyBJgaOjSRI0w0kmrQ", "gVGuKveDeddXJzh5PaouiQlIwgfOoZnh", "qzMEUGGJ0FpDLYRljtzJ24rj8XT6rBKz", "LijUR", "ZVB7ZDT4TSe2rtQPBLBW6RwhtV59NTLq"};
    }

    public W6() {
    }

    public static int A0Q(AA[] r6, TrackGroup r7) throws C31519c {
        int formatSupportLevel = r6.length;
        int trackIndex = 0;
        int r3 = 0;
    L3:
        int bestRendererIndex = r6.length;
        if (r3 >= bestRendererIndex) goto L15;
        AA r2 = r6[r3];
        int bestFormatSupportLevel = 0;
    L6:
        int bestRendererIndex2 = r7.A01;
        if (bestFormatSupportLevel >= bestRendererIndex2) goto L14;
        int bestRendererIndex3 = r2.AGe(r7.A01(bestFormatSupportLevel));
        int bestRendererIndex4 = bestRendererIndex3 & 7;
        if (bestRendererIndex4 <= trackIndex) goto L13;
        formatSupportLevel = r3;
        trackIndex = bestRendererIndex4;
        if (trackIndex != 4) goto L13;
        return formatSupportLevel;
    L13:
        bestFormatSupportLevel = bestFormatSupportLevel + 1;
        goto L6
    L14:
        r3 = r3 + 1;
        goto L3
    L15:
        return formatSupportLevel;
    }

    public static int[] A0R(AA r3, TrackGroup r4) throws C31519c {
        int[] r2 = new int[r4.A01];
        int i = 0;
    L4:
        if (i >= r4.A01) goto L6;
        r2[i] = r3.AGe(r4.A01(i));
        i = i + 1;
        goto L4
    L6:
        return r2;
    }

    public static int[] A0S(AA[] r3) throws C31519c {
        int[] r2 = new int[r3.length];
        int i = 0;
    L4:
        if (i >= r2.length) goto L6;
        r2[i] = r3[i].AGg();
        i = i + 1;
        goto L4
    L6:
        return r2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3320Gj
    public final C3321Gk A0T(AA[] r13, TrackGroupArray r14) throws C31519c {
        int[] r6 = new int[r13.length + 1];
        TrackGroup[][] r5 = new TrackGroup[r13.length + 1][];
        int[][][] r10 = new int[r13.length + 1][][];
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L10;
        r5[r3] = new TrackGroup[r14.A01];
        r10[r3] = new int[r14.A01][];
        if (A01[2].charAt(17) != 'V') goto L8;
        A01[1] = "";
        r3 = r3 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        int[] r9 = A0S(r13);
        int rendererIndex = 0;
    L12:
        if (rendererIndex >= r14.A01) goto L26;
        TrackGroup r4 = r14.A01(rendererIndex);
        int r7 = A0Q(r13, r4);
        int r8 = r13.length;
        if (A01[4].charAt(3) == 'u') goto L19;
        A01[6] = "flHuZy9qfiSfYNp536tqdaojA4";
        if (r7 != r8) goto L22;
    L17:
        int[] rendererTrackGroupCounts = new int[r4.A01];
    L18:
        int r1 = r6[r7];
        r5[r7][r1] = r4;
        r10[r7][r1] = rendererTrackGroupCounts;
        r6[r7] = r6[r7] + 1;
        rendererIndex = rendererIndex + 1;
    L22:
        AA r11 = r13[r7];
        if (A01[4].charAt(3) == 'u') goto L25;
        rendererTrackGroupCounts = A0R(r11, r4);
        goto L18
    L25:
        A01[1] = "";
        rendererTrackGroupCounts = A0R(r11, r4);
        goto L18
    L19:
        String[] r2 = A01;
        r2[7] = "D4rc1OneeydPNAn3BWDV4yQ6n9XdhHzA";
        r2[3] = "1lNTPVAxZlA71NpHB66K3LVNnVnwQcNq";
        if (r7 != r8) goto L22;
    L26:
        TrackGroupArray[] r12 = new TrackGroupArray[r13.length];
        int[] r15 = new int[r13.length];
        int r16 = 0;
    L28:
        if (r16 >= r13.length) goto L30;
        int r17 = r6[r16];
        r12[r16] = new TrackGroupArray((TrackGroup[]) IF.A0k(r5[r16], r17));
        r10[r16] = (int[][]) IF.A0k(r10[r16], r17);
        r15[r16] = r13[r16].A8C();
        r16 = r16 + 1;
        goto L28
    L30:
        int r18 = r6[r13.length];
        C3315Ge r19 = new C3315Ge(r15, r12, r9, r10, new TrackGroupArray((TrackGroup[]) IF.A0k(r5[r13.length], r18)));
        Pair<AB[], InterfaceC3317Gg[]> r0 = A0V(r19, r10, r9);
        return new C3321Gk((AB[]) r0.first, (InterfaceC3317Gg[]) r0.second, r19);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3320Gj
    public final void A0U(Object r1) {
        this.A00 = (C3315Ge) r1;
    }
}
