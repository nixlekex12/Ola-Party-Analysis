package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3194Au {
    public static byte[] A0P;
    public static String[] A0Q;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public AudioTrack A0H;
    public C3191Ar A0I;
    public Method A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public final InterfaceC3192As A0N;
    public final long[] A0O;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0P, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A0P = new byte[]{48, 46, 61, 21, 42, 61, 46, 55, 44, 66};
    }

    static {
        A0Q = new String[]{"G0ejmsNLWo5N4HwPMLJOyhcWTLvm5k", "AaVAi8kEbPSTq7WMPq", "3SFwMFVKqfYZc9yidXjkKt9eYi", "MpavoNzourXMB6MEjk2fzdRtD4ZxlK4T", "tgtkP63ogxvavW2iBkIKDzfLLaZpZCzK", "ybOdqEkHneyM4wZj2LwFYBNLYP9L294", "eNRXQ28nuUhO04KATDB8SwCNKP", "apyaz1fP5pXVrlGks8RRBsGavNttMFUQ"};
        A06();
    }

    public C3194Au(InterfaceC3192As r5) {
        this.A0N = (InterfaceC3192As) AbstractC3336Ha.A01(r5);
        if (IF.A02 >= 18) goto L8;
    L5:
        this.A0O = new long[10];
        return;
    L8:
        this.A0J = AudioTrack.class.getMethod(A03(0, 10, 75), null);     // Catch: NoSuchMethodException -> L7
        goto L5
    }

    private long A00() {
        if (this.A0G == (-9223372036854775807L)) goto L6;
        long r4 = (((long) this.A03) * ((SystemClock.elapsedRealtime() * 1000) - this.A0G)) / 1000000;
        long framesSinceStop = this.A06;
        long elapsedTimeSinceStopUs = this.A0F;
        return Math.min(framesSinceStop, elapsedTimeSinceStopUs + r4);
    L6:
        int r7 = this.A0H.getPlayState();
        if (r7 != 1) goto L9;
        return 0;
    L9:
        int state = this.A0H.getPlaybackHeadPosition();
        long r3 = ((long) state) & 4294967295L;
        if (this.A0M == false) goto L20;
        if (r7 != 2) goto L18;
        String[] r2 = A0Q;
        String r1 = r2[7];
        String r5 = r2[3];
        int r6 = r1.charAt(23);
        int state2 = r5.charAt(23);
        if (r6 == state2) goto L43;
        A0Q[1] = "2Rrhrvg7XFDDHkaxdizPj4VES";
        if (r3 != 0) goto L18;
        this.A0C = this.A0A;
        goto L18
    L43:
        throw new RuntimeException();
    L18:
        r3 = r3 + this.A0C;
    L20:
        if (IF.A02 > 28) goto L38;
        if (r3 != 0) goto L36;
        long r0 = this.A0A;
        if (A0Q[1].length() == 9) goto L34;
        A0Q[5] = "5rZ1QvooVelNPm3umI";
        if (r0 <= 0) goto L36;
    L28:
        if (r7 != 3) goto L36;
        if (this.A07 != (-9223372036854775807L)) goto L33;
        this.A07 = SystemClock.elapsedRealtime();
    L33:
        return this.A0A;
    L34:
        if (r0 > 0) goto L28;
    L36:
        this.A07 = -9223372036854775807L;
    L38:
        if (this.A0A <= r3) goto L40;
        this.A0D++;
    L40:
        this.A0A = r3;
        return (this.A0D << 32) + r3;
    }

    private long A01() {
        return A02(A00());
    }

    private long A02(long r5) {
        return (1000000 * r5) / ((long) this.A03);
    }

    private void A04() {
        long systemTimeUs = A01();
        if (systemTimeUs != 0) goto L5;
        return;
    L5:
        long r2 = System.nanoTime() / 1000;
        long playbackPositionUs = this.A09;
        if ((r2 - playbackPositionUs) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L15;
        long[] r9 = this.A0O;
        int r8 = this.A01;
        long playbackPositionUs2 = systemTimeUs - r2;
        r9[r8] = playbackPositionUs2;
        this.A01 = (r8 + 1) % 10;
        int r0 = this.A04;
        if (r0 >= 10) goto L10;
        this.A04 = r0 + 1;
    L10:
        this.A09 = r2;
        this.A0E = 0;
        int r10 = 0;
    L11:
        int r1 = this.A04;
        if (r10 >= r1) goto L15;
        long playbackPositionUs3 = r1;
        this.A0E = this.A0E + (this.A0O[r10] / playbackPositionUs3);
        r10 = r10 + 1;
    L15:
        if (this.A0M == false) goto L17;
        return;
    L17:
        A08(r2, systemTimeUs);
        A07(r2);
    }

    private void A05() {
        this.A0E = 0;
        this.A04 = 0;
        this.A01 = 0;
        this.A09 = 0;
    }

    private void A07(long r9) {
        if (this.A0L == false) goto L21;
        Method r5 = this.A0J;
        if (A0Q[1].length() == 9) goto L15;
        A0Q[5] = "5gTCJ";
        if (r5 != null) goto L9;
        return;
    L9:
        if ((r9 - this.A08) >= 500000) goto L19;
        return;
    L19:
        long r6 = (((long) ((Integer) r5.invoke(this.A0H, null)).intValue()) * 1000) - this.A05;     // Catch: Exception -> L16
        this.A0B = r6;     // Catch: Exception -> L16
        long r1 = Math.max(r6, 0);     // Catch: Exception -> L16
        this.A0B = r1;     // Catch: Exception -> L16
        if (r1 <= 5000000) goto L17;
        this.A0N.ABv(r1);     // Catch: Exception -> L16
        this.A0B = 0;     // Catch: Exception -> L16
    L17:
        this.A08 = r9;
        return;
    L16:
        this.A0J = null;
        goto L17
    L15:
        throw new RuntimeException();
    }

    private void A08(long r15, long audioTimestampSystemTimeUs) {
        if (this.A0I.A08(r15) == true) goto L5;
        return;
    L5:
        long r8 = this.A0I.A02();
        long r6 = this.A0I.A01();
        if (Math.abs(r8 - r15) <= 5000000) goto L10;
        this.A0N.ADH(r6, r8, r15, audioTimestampSystemTimeUs);
        this.A0I.A04();
        return;
    L10:
        if (Math.abs(A02(r6) - audioTimestampSystemTimeUs) <= 5000000) goto L12;
        this.A0N.ACi(r6, r8, r15, audioTimestampSystemTimeUs);
        this.A0I.A04();
        return;
    L12:
        this.A0I.A03();
    }

    private boolean A09() {
        if (this.A0M == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A0H.getPlayState() != 2) goto L10;
        if (A00() != 0) goto L10;
        return true;
    }

    public static boolean A0A(int r4) {
        if (IF.A02 < 23) goto L5;
    L10:
        return false;
    L5:
        if (r4 == 5) goto L13;
        String[] r2 = A0Q;
        String r1 = r2[6];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L9;
        A0Q[0] = "NO";
        if (r4 != 6) goto L10;
    L9:
        throw new RuntimeException();
    L13:
        return true;
    }

    public final int A0B(long r5) {
        int bytesPending = (int) (r5 - (A00() * ((long) this.A02)));
        return this.A00 - bytesPending;
    }

    public final long A0C(boolean r9) {
        if (this.A0H.getPlayState() != 3) goto L5;
        A04();
    L5:
        long elapsedSinceTimestampUs = System.nanoTime() / 1000;
        if (this.A0I.A06() == false) goto L21;
        long systemTimeUs = this.A0I.A01();
        long timestampPositionUs = A02(systemTimeUs);
        boolean r3 = this.A0I.A07();
        if (A0Q[1].length() == 9) goto L19;
        String[] r2 = A0Q;
        r2[7] = "B2EPmPjaxRfTTctNgZbFUDggQYGnhm7g";
        r2[3] = "gdL6KIe4ggUqKImq5hrR6J8T2bfxhE0p";
        if (r3 == true) goto L12;
        return timestampPositionUs;
    L12:
        C3191Ar r4 = this.A0I;
        String[] r5 = A0Q;
        String r1 = r5[6];
        String r0 = r5[2];
        if (r1.length() == r0.length()) goto L16;
        long systemTimeUs2 = r4.A02();
        return timestampPositionUs + (elapsedSinceTimestampUs - systemTimeUs2);
    L16:
        A0Q[5] = "zkTTFu0HqLBb6JIYxZc4CSGv3";
        long systemTimeUs3 = r4.A02();
        return timestampPositionUs + (elapsedSinceTimestampUs - systemTimeUs3);
    L19:
        throw new RuntimeException();
    L21:
        if (this.A04 != 0) goto L26;
        long systemTimeUs4 = A01();
    L23:
        if (r9 == true) goto L27;
        long positionUs = this.A0B;
        return systemTimeUs4 - positionUs;
    L27:
        return systemTimeUs4;
    L26:
        long systemTimeUs5 = this.A0E;
        systemTimeUs4 = systemTimeUs5 + elapsedSinceTimestampUs;
        goto L23
    }

    public final void A0D() {
        A05();
        this.A0H = null;
        this.A0I = null;
    }

    public final void A0E() {
        this.A0I.A05();
    }

    public final void A0F(long r5) {
        this.A0F = A00();
        this.A0G = SystemClock.elapsedRealtime() * 1000;
        this.A06 = r5;
    }

    public final void A0G(AudioTrack r6, int r7, int r8, int r9) {
        this.A0H = r6;
        this.A02 = r8;
        this.A00 = r9;
        this.A0I = new C3191Ar(r6);
        this.A03 = r6.getSampleRate();
        this.A0M = A0A(r7);
        boolean r0 = IF.A0c(r7);
        this.A0L = r0;
        if (r0 == false) goto L7;
        long r1 = A02(r9 / r8);
    L5:
        this.A05 = r1;
        this.A0A = 0;
        this.A0D = 0;
        this.A0C = 0;
        this.A0K = false;
        this.A0G = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A0B = 0;
        return;
    L7:
        r1 = -9223372036854775807L;
        goto L5
    }

    public final boolean A0H() {
        if (this.A0H.getPlayState() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0I() {
        A05();
        if (this.A0G != (-9223372036854775807L)) goto L6;
        this.A0I.A05();
        return true;
    L6:
        return false;
    }

    public final boolean A0J(long r4) {
        if (r4 <= A00()) goto L5;
    L6:
        return true;
    L5:
        if (A09() == true) goto L6;
        return false;
    }

    public final boolean A0K(long r6) {
        if (this.A07 != (-9223372036854775807L)) goto L5;
    L10:
        return false;
    L5:
        if (r6 <= 0) goto L10;
        if ((SystemClock.elapsedRealtime() - this.A07) < 200) goto L10;
        return true;
    }

    public final boolean A0L(long r9) {
        int r7 = this.A0H.getPlayState();
        if (this.A0M == true) goto L5;
    L12:
        boolean hadData = this.A0K;
        boolean r0 = A0J(r9);
        this.A0K = r0;
        if (hadData == false) goto L19;
        if (r0 == true) goto L19;
        if (r7 == 1) goto L19;
        InterfaceC3192As r3 = this.A0N;
        if (r3 == null) goto L19;
        r3.ADQ(this.A00, C9W.A01(this.A05));
    L19:
        return true;
    L5:
        if (r7 != 2) goto L8;
        this.A0K = false;
        return false;
    L8:
        if (r7 != 1) goto L12;
        if (A00() != 0) goto L12;
        return false;
    }
}
