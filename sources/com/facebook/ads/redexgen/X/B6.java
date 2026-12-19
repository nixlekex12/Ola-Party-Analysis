package com.facebook.ads.redexgen.X;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B6 {
    public static String[] A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    static {
        A0M = new String[]{"OjKCpSHRaQgRVuqtUlgsb9O8", "00OaDgM7p4igg1vHbesCR74DVTlAeC7z", "TzmlGabo8AOjcKFjChfq2OdnE6jP", "eUJX5SGKEEZf9vIFl", "j2zFnhkJHUredpBjDjfUiogYLN6sD6KJ", "gWZYAfYL2BaqEY2VQTncveV2", "fwiYKc5SQMrWihGSp5I7vQU09P9mYkrS", "9p8sUcgEmhCbeCaZ4cFvJcsv2VoCKNVu"};
    }

    public B6(int r3, int r4, float r5, float r6, int r7) {
        this.A0H = r3;
        this.A0G = r4;
        this.A0F = r5;
        this.A0D = r6;
        this.A0E = r3 / r7;
        this.A0K = r3 / 400;
        int r0 = r3 / 65;
        this.A0I = r0;
        int r1 = r0 * 2;
        this.A0J = r1;
        this.A0L = new short[r1];
        this.A0A = new short[r1 * r4];
        this.A0B = new short[r1 * r4];
        this.A0C = new short[r1 * r4];
    }

    private int A00(int r3) {
        int r1 = Math.min(this.A0J, this.A09);
        A0D(this.A0A, r3, r1);
        int frameCount = this.A09;
        this.A09 = frameCount - r1;
        return r1;
    }

    private int A01(short[] r8, int r9) {
        int r6 = this.A0H;
        if (r6 <= 4000) goto L25;
        int r7 = r6 / 4000;
    L5:
        int skip = this.A0G;
        if (skip != 1) goto L13;
        if (r7 != 1) goto L13;
        int r1 = this.A0K;
        int skip2 = this.A0I;
        int minP = A04(r8, r9, r1, skip2);
    L9:
        int r5 = this.A02;
        int maxP = this.A01;
        String[] r2 = A0M;
        String r3 = r2[5];
        String r0 = r2[0];
        int period = r3.length();
        int skip3 = r0.length();
        if (period != skip3) goto L12;
        A0M[1] = "8bhQeTnLevaZP1Rdp3IHUAHszuXZY5fw";
        if (A0F(r5, maxP) == false) goto L31;
        int period2 = this.A08;
    L29:
        int skip4 = this.A02;
        this.A07 = skip4;
        this.A08 = minP;
        return period2;
    L31:
        period2 = minP;
        goto L29
    L12:
        throw new RuntimeException();
    L13:
        A0E(r8, r9, r7);
        short[] r4 = this.A0L;
        int r10 = this.A0K / r7;
        int skip5 = this.A0I;
        minP = A04(r4, 0, r10, skip5 / r7);
        if (r7 == 1) goto L9;
        int minP2 = minP * r7;
        int skip6 = r7 * 4;
        int period3 = minP2 - skip6;
        int r11 = (r7 * 4) + minP2;
        int skip7 = this.A0K;
        if (period3 >= skip7) goto L18;
        period3 = this.A0K;
    L18:
        int skip8 = this.A0I;
        if (r11 <= skip8) goto L21;
        r11 = this.A0I;
    L21:
        int skip9 = this.A0G;
        if (skip9 != 1) goto L24;
        minP = A04(r8, r9, period3, r11);
        goto L9
    L24:
        A0E(r8, r9, 1);
        minP = A04(this.A0L, 0, period3, r11);
        goto L9
    L25:
        r7 = 1;
        goto L5
    }

    private int A02(short[] r14, int r15, float r16, int r17) {
        if (r16 >= 0.5f) goto L7;
        int r5 = (int) ((r17 * r16) / (1.0f - r16));
    L5:
        int newFrameCount = r17 + r5;
        short[] r4 = A0G(this.A0B, this.A05, newFrameCount);
        this.A0B = r4;
        int r3 = this.A0G;
        int newFrameCount2 = this.A05;
        System.arraycopy(r14, r15 * r3, r4, newFrameCount2 * r3, r3 * r17);
        A0C(r5, this.A0G, this.A0B, this.A05 + r17, r14, r15 + r17, r14, r15);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + (r17 + r5);
        return r5;
    L7:
        r5 = r17;
        int newFrameCount4 = (int) ((r17 * ((2.0f * r16) - 1.0f)) / (1.0f - r16));
        this.A09 = newFrameCount4;
        goto L5
    }

    private int A03(short[] r11, int r12, float r13, int r14) {
        if (r13 < 2.0f) goto L7;
        int newFrameCount = (int) (r14 / (r13 - 1.0f));
    L5:
        short[] r1 = this.A0B;
        int newFrameCount2 = this.A05;
        short[] r4 = A0G(r1, newFrameCount2, newFrameCount);
        this.A0B = r4;
        A0C(newFrameCount, this.A0G, r4, this.A05, r11, r12, r11, r12 + r14);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + newFrameCount;
        return newFrameCount;
    L7:
        this.A09 = (int) ((r14 * (2.0f - r13)) / (r13 - 1.0f));
        newFrameCount = r14;
        goto L5
    }

    private int A04(short[] r9, int r10, int r11, int r12) {
        int r7 = 0;
        int r6 = 255;
        int period = 1;
        int maxDiff = 0;
        int bestPeriod = this.A0G;
        int r13 = r10 * bestPeriod;
    L3:
        if (r11 > r12) goto L14;
        int diff = 0;
        int minDiff = 0;
    L5:
        if (minDiff >= r11) goto L7;
        int bestPeriod2 = r13 + minDiff;
        short r1 = r9[bestPeriod2];
        int bestPeriod3 = r13 + r11;
        int worstPeriod = r1 - r9[bestPeriod3 + minDiff];
        int bestPeriod4 = Math.abs(worstPeriod);
        diff = diff + bestPeriod4;
        minDiff = minDiff + 1;
        goto L5
    L7:
        int worstPeriod2 = diff * r7;
        int bestPeriod5 = period * r11;
        if (worstPeriod2 >= bestPeriod5) goto L10;
        period = diff;
        r7 = r11;
    L10:
        int worstPeriod3 = diff * r6;
        int bestPeriod6 = maxDiff * r11;
        if (worstPeriod3 <= bestPeriod6) goto L13;
        maxDiff = diff;
        r6 = r11;
    L13:
        r11 = r11 + 1;
        goto L3
    L14:
        this.A02 = period / r7;
        this.A01 = maxDiff / r6;
        return r7;
    }

    private short A05(short[] r7, int r8, int r9, int r10) {
        short r5 = r7[r8];
        short r4 = r7[this.A0G + r8];
        int rightPosition = this.A03 * r9;
        int r0 = this.A04;
        int r1 = r0 * r10;
        int position = (r0 + 1) * r10;
        int r2 = position - rightPosition;
        int position2 = position - r1;
        short left = (short) (((r2 * r5) + ((position2 - r2) * r4)) / position2);
        return left;
    }

    private void A06() {
        int r6 = this.A05;
        float r7 = this.A0F;
        float r0 = this.A0D;
        float r8 = r7 / r0;
        float r5 = this.A0E * r0;
        if (r8 <= 1.00001d) goto L5;
    L6:
        A07(r8);
    L8:
        if (r5 == 1.0f) goto L12;
        A08(r5, r6);
        return;
    L12:
        return;
    L5:
        if (r8 < 0.99999d) goto L6;
        A0D(this.A0A, 0, this.A00);
        this.A00 = 0;
        goto L8
    }

    private void A07(float r9) {
        if (this.A00 >= this.A0J) goto L5;
        return;
    L5:
        int r7 = this.A00;
        int r6 = 0;
    L6:
        int frameCount = this.A09;
        if (frameCount <= 0) goto L13;
        int frameCount2 = A00(r6);
        r6 = r6 + frameCount2;
    L9:
        int frameCount3 = this.A0J;
        if ((frameCount3 + r6) <= r7) goto L6;
        A0B(r6);
        return;
    L13:
        int r5 = A01(this.A0A, r6);
        if (r9 <= 1.0d) goto L16;
        int frameCount4 = A03(this.A0A, r6, r9, r5);
        r6 = r6 + (frameCount4 + r5);
        goto L9
    L16:
        int frameCount5 = A02(this.A0A, r6, r9, r5);
        r6 = r6 + frameCount5;
        goto L9
    }

    private void A08(float r10, int r11) {
        if (this.A05 != r11) goto L5;
        return;
    L5:
        int r6 = (int) (this.A0H / r10);
        int r5 = this.A0H;
    L7:
        if (r6 > 16384) goto L9;
        if (r5 > 16384) goto L9;
        A09(r11);
        int r7 = 0;
    L11:
        int oldSampleRate = this.A06;
        int newSampleRate = oldSampleRate - 1;
        boolean r4 = true;
        if (r7 >= newSampleRate) goto L40;
    L13:
        int r8 = this.A04;
        if (A0M[1].charAt(13) != 49) goto L16;
        A0M[3] = "26TQ7N8S6PTfGLZ92";
        int oldSampleRate2 = (r8 + 1) * r6;
        int r3 = this.A03;
        int newSampleRate2 = r3 * r5;
        if (oldSampleRate2 <= newSampleRate2) goto L29;
        short[] r1 = this.A0B;
        int newSampleRate3 = this.A05;
        this.A0B = A0G(r1, newSampleRate3, 1);
        int i = 0;
    L20:
        int r9 = this.A0G;
        String[] r2 = A0M;
        String r12 = r2[7];
        String r13 = r2[4];
        int oldSampleRate3 = r12.charAt(8);
        int newSampleRate4 = r13.charAt(8);
        if (oldSampleRate3 == newSampleRate4) goto L25;
        A0M[3] = "VbKq7NM7PdmAUrole";
        if (i < r9) goto L24;
    L28:
        int newSampleRate5 = this.A03;
        this.A03 = newSampleRate5 + 1;
        int newSampleRate6 = this.A05;
        this.A05 = newSampleRate6 + 1;
    L24:
        this.A0B[(this.A05 * r9) + i] = A05(this.A0C, (r9 * r7) + i, r5, r6);
        i = i + 1;
        goto L20
    L25:
        A0M[2] = "aOt6eVUEyRCtQxkUrkKyixjvz9Bn1k7";
        if (i >= r9) goto L28;
    L29:
        int newSampleRate7 = r8 + 1;
        this.A04 = newSampleRate7;
        if (newSampleRate7 != r5) goto L38;
        String[] r14 = A0M;
        String r15 = r14[5];
        String r0 = r14[0];
        int oldSampleRate4 = r15.length();
        int newSampleRate8 = r0.length();
        if (oldSampleRate4 != newSampleRate8) goto L34;
        A0M[6] = "dm69MZtNxJx8v5BsJDIKlnc92CG6PQ3Q";
        this.A04 = 0;
        if (r3 != r6) goto L39;
    L37:
        AbstractC3336Ha.A04(r4);
        this.A03 = 0;
        goto L38
    L39:
        r4 = false;
        goto L37
    L34:
        throw new RuntimeException();
    L38:
        r7 = r7 + 1;
        goto L11
    L16:
        throw new RuntimeException();
    L40:
        A0A(oldSampleRate - 1);
        return;
    L9:
        r6 = r6 / 2;
        r5 = r5 / 2;
        goto L7
    }

    private void A09(int r7) {
        int r5 = this.A05 - r7;
        short[] r1 = this.A0C;
        int frameCount = this.A06;
        short[] r4 = A0G(r1, frameCount, r5);
        this.A0C = r4;
        short[] r3 = this.A0B;
        int r2 = this.A0G;
        int frameCount2 = this.A06;
        System.arraycopy(r3, r7 * r2, r4, frameCount2 * r2, r2 * r5);
        this.A05 = r7;
        int frameCount3 = this.A06;
        this.A06 = frameCount3 + r5;
    }

    private void A0A(int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        short[] r3 = this.A0C;
        int r0 = this.A0G;
        System.arraycopy(r3, r5 * r0, r3, 0, (this.A06 - r5) * r0);
        this.A06 -= r5;
    }

    private void A0B(int r5) {
        int r3 = this.A00 - r5;
        short[] r2 = this.A0A;
        int r1 = this.A0G;
        System.arraycopy(r2, r5 * r1, r2, 0, r1 * r3);
        this.A00 = r3;
    }

    public static void A0C(int r7, int r8, short[] r9, int r10, short[] r11, int r12, short[] r13, int r14) {
        int r5 = 0;
    L3:
        if (r5 >= r8) goto L8;
        int r6 = (r10 * r8) + r5;
        int t = (r14 * r8) + r5;
        int d = (r12 * r8) + r5;
        int u = 0;
    L5:
        if (u >= r7) goto L7;
        int i = r7 - u;
        int o = r11[d] * i;
        int i2 = r13[t] * u;
        r9[r6] = (short) ((o + i2) / r7);
        r6 = r6 + r8;
        d = d + r8;
        t = t + r8;
        u = u + 1;
        goto L5
    L7:
        r5 = r5 + 1;
        goto L3
    }

    private void A0D(short[] r4, int r5, int r6) {
        short[] r2 = A0G(this.A0B, this.A05, r6);
        this.A0B = r2;
        int r1 = this.A0G;
        System.arraycopy(r4, r5 * r1, r2, this.A05 * r1, r1 * r6);
        this.A05 += r6;
    }

    private void A0E(short[] r7, int r8, int r9) {
        int r5 = this.A0J / r9;
        int frameCount = this.A0G;
        int j = frameCount * r9;
        int r10 = r8 * frameCount;
        int value = 0;
    L3:
        if (value >= r5) goto L8;
        int samplesPerValue = 0;
        int i = 0;
    L5:
        if (i >= j) goto L7;
        samplesPerValue = samplesPerValue + r7[((value * j) + r10) + i];
        i = i + 1;
        goto L5
    L7:
        this.A0L[value] = (short) (samplesPerValue / j);
        value = value + 1;
        goto L3
    }

    private boolean A0F(int r4, int r5) {
        if (r4 != 0) goto L5;
    L6:
        return false;
    L5:
        if (this.A08 == 0) goto L6;
        if (r5 <= (r4 * 3)) goto L11;
        return false;
    L11:
        if ((r4 * 2) > (this.A07 * 3)) goto L13;
        return false;
    L13:
        return true;
    }

    private short[] A0G(short[] r3, int r4, int r5) {
        int r0 = r3.length;
        int r1 = this.A0G;
        int currentCapacityFrames = r0 / r1;
        if ((r4 + r5) > currentCapacityFrames) goto L6;
        return r3;
    L6:
        return Arrays.copyOf(r3, r1 * (((currentCapacityFrames * 3) / 2) + r5));
    }

    public final int A0H() {
        return this.A05;
    }

    public final void A0I() {
        this.A00 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0J() {
        int r6 = this.A00;
        float r3 = this.A0F;
        float r0 = this.A0D;
        float r = r3 / r0;
        float r2 = this.A0E * r0;
        int r5 = this.A05;
        float s = r6;
        int remainingFrameCount = this.A06;
        int r7 = r5 + ((int) ((((s / r) + remainingFrameCount) / r2) + 0.5f));
        short[] r4 = this.A0A;
        int r1 = this.A00;
        int remainingFrameCount2 = this.A0J;
        this.A0A = A0G(r4, r1, (remainingFrameCount2 * 2) + r6);
        int xSample = 0;
    L3:
        int r8 = this.A0J;
        int remainingFrameCount3 = r8 * 2;
        int r9 = this.A0G;
        if (xSample >= (remainingFrameCount3 * r9)) goto L6;
        this.A0A[(r9 * r6) + xSample] = 0;
        xSample = xSample + 1;
        goto L3
    L6:
        int remainingFrameCount4 = r8 * 2;
        this.A00 += remainingFrameCount4;
        A06();
        int remainingFrameCount5 = this.A05;
        if (remainingFrameCount5 <= r7) goto L9;
        this.A05 = r7;
    L9:
        this.A00 = 0;
        this.A09 = 0;
        this.A06 = 0;
    }

    public final void A0K(ShortBuffer r6) {
        int r4 = Math.min(r6.remaining() / this.A0G, this.A05);
        short[] r1 = this.A0B;
        int framesToRead = this.A0G;
        r6.put(r1, 0, framesToRead * r4);
        int r2 = this.A05 - r4;
        this.A05 = r2;
        short[] r3 = this.A0B;
        int framesToRead2 = this.A0G;
        System.arraycopy(r3, r4 * framesToRead2, r3, 0, r2 * framesToRead2);
    }

    public final void A0L(ShortBuffer r6) {
        int r4 = r6.remaining();
        int framesToWrite = this.A0G;
        int r5 = r4 / framesToWrite;
        short[] r2 = A0G(this.A0A, this.A00, r5);
        this.A0A = r2;
        int bytesToWrite = this.A00;
        r6.get(r2, bytesToWrite * this.A0G, ((framesToWrite * r5) * 2) / 2);
        this.A00 += r5;
        A06();
    }
}
