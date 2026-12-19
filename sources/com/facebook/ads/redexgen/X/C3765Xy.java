package com.facebook.ads.redexgen.X;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.mediation.MaxErrorCodes;
import com.facebook.ads.internal.exoplayer2.thirdparty.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3765Xy implements InterfaceC3188Ao {
    public static boolean A0p;
    public static boolean A0q;
    public static byte[] A0r;
    public static String[] A0s;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public AudioTrack A0M;
    public AudioTrack A0N;
    public C31719x A0O;
    public C31719x A0P;
    public AT A0Q;
    public InterfaceC3186Am A0R;
    public ByteBuffer A0S;
    public ByteBuffer A0T;
    public ByteBuffer A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public byte[] A0c;
    public InterfaceC3175Ab[] A0d;
    public ByteBuffer[] A0e;
    public final ConditionVariable A0f;
    public final AU A0g;
    public final C3194Au A0h;
    public final Y1 A0i;
    public final InterfaceC3197Ax A0j;
    public final C3759Xs A0k;
    public final ArrayDeque<C3199Az> A0l;
    public final boolean A0m;
    public final InterfaceC3175Ab[] A0n;
    public final InterfaceC3175Ab[] A0o;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private AudioTrack A0F(int r9) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, r9);
    }

    public static String A0I(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0r, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0O() {
        A0r = new byte[]{33, 45, 106, 98, 121, 45, 82, 102, 119, 122, 124, 71, 97, 114, 112, 120, 47, 2, 24, 8, 4, 5, 31, 2, 5, 30, 2, 31, 18, 75, 15, 14, 31, 14, 8, 31, 14, 15, 75, 48, 14, 19, 27, 14, 8, 31, 14, 15, 75, 33, 57, 38, 43, 38, 46, 78, 121, 111, 121, 104, 104, 117, 114, 123, 60, 111, 104, 125, 112, 112, 121, 120, 60, 125, 105, 120, 117, 115, 60, 104, 110, 125, 127, 119, 46, 21, 30, 3, 11, 30, 24, 15, 30, 31, 91, 26, 14, 31, 18, 20, 91, 30, 21, 24, 20, 31, 18, 21, 28, 65, 91, 58, 1, 28, 26, 31, 31, 0, 29, 27, 10, 11, 79, 12, 7, 14, 1, 1, 10, 3, 79, 12, 0, 26, 1, 27, 85, 79, 24, 121, 112, 108, 107, 122, 109, 41, 58, 40, 58};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void A4P(int r11, int r12, int r13, int r14, int[] r15, int r16, int r17) throws C3184Ak {
        boolean r8 = false;
        this.A06 = r13;
        this.A0X = IF.A0c(r11);
        if (this.A0m == true) goto L5;
    L29:
        boolean r0 = false;
    L9:
        this.A0a = r0;
        if (this.A0X == false) goto L12;
        this.A0B = IF.A05(r11, r12);
    L12:
        int r6 = r11;
        if (this.A0X == true) goto L15;
    L28:
        boolean r7 = false;
    L17:
        if (r7 == true) goto L19;
    L27:
        boolean r1 = false;
    L21:
        this.A0V = r1;
        if (r7 == false) goto L41;
        C3759Xs r4 = this.A0k;
        String[] r2 = A0s;
        if (r2[2].charAt(5) != r2[7].charAt(5)) goto L26;
        String[] r3 = A0s;
        r3[2] = "ej7gIOv1RSWnjsTxHmkmyi8L1IunU9uG";
        r3[7] = "hfKjQOc2MeS54BGnG6pnxpZTrszWdpVu";
        r4.A00(r16, r17);
        this.A0i.A00(r15);
        InterfaceC3175Ab[] r5 = A0V();
        int r9 = r5.length;
        int r10 = 0;
    L31:
        if (r10 >= r9) goto L41;
        InterfaceC3175Ab r18 = r5[r10];
        r8 = r8 | r18.A4Q(r13, r12, r6);
        if (r18.A8w() == false) goto L37;
        r12 = r18.A7X();
        r13 = r18.A7Z();
        r6 = r18.A7Y();
    L37:
        r10 = r10 + 1;
    L38:
        e = move-exception;
        throw new C3184Ak(e);
    L26:
        throw new RuntimeException();
    L41:
        switch(r12) {
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L49;
            case 4: goto L48;
            case 5: goto L47;
            case 6: goto L46;
            case 7: goto L45;
            case 8: goto L44;
            default: goto L43;
        };
    L44:
        int r19 = C9W.A00;
    L53:
        if (IF.A02 > 23) goto L60;
        if (A0I(139, 6, 21).equals(IF.A03) == false) goto L60;
        if (A0I(49, 6, 101).equals(IF.A05) == false) goto L60;
        switch(r12) {
            case 3: goto L84;
            case 4: goto L60;
            case 5: goto L84;
            case 6: goto L60;
            case 7: goto L83;
            default: goto L60;
        };
    L83:
        r19 = C9W.A00;
        goto L60
    L84:
        r19 = 252;
    L60:
        if (IF.A02 <= 25) goto L62;
    L82:
        boolean r20 = true;
    L68:
        if (r8 == false) goto L70;
    L85:
        reset();
        this.A0Z = r7;
        this.A0A = r13;
        this.A07 = r19;
        this.A08 = r6;
        if (this.A0X == false) goto L115;
        int r21 = IF.A05(r6, r12);
    L88:
        this.A09 = r21;
        if (r14 == 0) goto L92;
        this.A02 = r14;
        return;
    L92:
        boolean r22 = this.A0X;
        String[] r23 = A0s;
        if (r23[6].charAt(5) == r23[0].charAt(5)) goto L99;
        if (r22 == false) goto L102;
    L95:
        int r24 = AudioTrack.getMinBufferSize(r13, r19, this.A08);
        if (r24 == (-2)) goto L98;
    L97:
        AbstractC3336Ha.A04(r20);
        this.A02 = IF.A06(r24 * 4, ((int) A07(250000)) * this.A09, (int) Math.max(r24, A07(750000) * ((long) this.A09)));
        return;
    L98:
        r20 = false;
    L102:
        int r25 = this.A08;
        String[] r26 = A0s;
        if (r26[2].charAt(5) != r26[7].charAt(5)) goto L105;
        String[] r27 = A0s;
        r27[4] = "14nowEFL6Yk6bTHhGEAerIHyFS";
        r27[5] = "whsLbLpoTkO7JKoY0ylMAK08jN";
        if (r25 != 5) goto L109;
    L110:
        this.A02 = 20480;
        return;
    L109:
        if (r25 == 6) goto L110;
        if (r25 != 7) goto L114;
        this.A02 = 49152;
        return;
    L114:
        this.A02 = 294912;
        return;
    L105:
        throw new RuntimeException();
    L99:
        String[] r28 = A0s;
        r28[6] = "DTWWXXvppHPLDuHJPaEYpRthtIw4YpkI";
        r28[0] = "uyl1CXNLwzeT5NMhWvVG28BgBRP6XYYa";
        if (r22 == false) goto L102;
    L115:
        r21 = -1;
        goto L88
    L70:
        if (A0U() == false) goto L85;
        if (this.A08 != r6) goto L85;
        int r29 = this.A0A;
        String[] r30 = A0s;
        if (r30[4].length() == r30[5].length()) goto L79;
        if (r29 != r13) goto L85;
    L77:
        if (this.A07 != r19) goto L85;
        return;
    L79:
        String[] r31 = A0s;
        r31[6] = "u2P4sXJj5H8su2Kql34JpmWdGsVOFAs5";
        r31[0] = "NVG4MXG40xPwcgngyVWUBbOvox4lVKJJ";
        if (r29 != r13) goto L85;
    L62:
        if (A0I(145, 4, 69).equals(IF.A03) == false) goto L82;
        if (this.A0X == true) goto L82;
        r20 = true;
        if (r12 != 1) goto L68;
        r19 = 12;
        goto L68
    L45:
        r19 = 1276;
        goto L53
    L46:
        r19 = 252;
        goto L53
    L47:
        r19 = 220;
        goto L53
    L48:
        r19 = MaxErrorCodes.NO_FILL;
        goto L53
    L49:
        r19 = 28;
        goto L53
    L50:
        r19 = 12;
        goto L53
    L51:
        r19 = 4;
        goto L53
    L43:
        throw new C3184Ak(A0I(111, 27, 101) + r12);
    L19:
        if (this.A0a == true) goto L27;
        r1 = true;
        goto L21
    L15:
        if (r11 == 4) goto L28;
        r7 = true;
        goto L17
    L5:
        if (A90(1073741824) == false) goto L29;
        if (IF.A0b(r11) == false) goto L29;
        r0 = true;
        goto L9
    }

    static {
        A0s = new String[]{"hUCCDXcY4t01difYD4QJmSlSRe7RVS9F", "yHOnf8lHgEM0FI0EKX1KbB3TaozNa", "kXByBOPR65DToxooqsu0gGt9HKAYl4Vo", "NIkyagP1AzDGImvyfrRhWneTEqqmK", "aXPRHAu0VDe5efXXlwPVbrYy41", "xYrm6yKJij65q9D2CisZETvgfz", "Fi2DTXQipqprJDEroL63LN5SWS4FAMqA", "8o6UBOAn3xAy4ZEKn0SjK2UR42QgxF0P"};
        A0O();
        A0p = false;
        A0q = false;
    }

    public C3765Xy(AU r8, InterfaceC3197Ax r9, boolean r10) {
        this.A0g = r8;
        this.A0j = (InterfaceC3197Ax) AbstractC3336Ha.A01(r9);
        this.A0m = r10;
        this.A0f = new ConditionVariable(true);
        this.A0h = new C3194Au(new C3766Xz(this, null));
        Y1 r5 = new Y1();
        this.A0i = r5;
        C3759Xs r4 = new C3759Xs();
        this.A0k = r4;
        ArrayList<AudioProcessor> toIntPcmAudioProcessors = new ArrayList();
        Collections.addAll(toIntPcmAudioProcessors, new InterfaceC3175Ab[]{new C3762Xv(), r5, r4});
        Collections.addAll(toIntPcmAudioProcessors, r9.A64());
        this.A0o = (InterfaceC3175Ab[]) toIntPcmAudioProcessors.toArray(new InterfaceC3175Ab[toIntPcmAudioProcessors.size()]);
        this.A0n = new InterfaceC3175Ab[]{new C3764Xx()};
        this.A00 = 1.0f;
        this.A0D = 0;
        this.A0Q = AT.A04;
        this.A01 = 0;
        this.A0P = C31719x.A04;
        this.A04 = -1;
        this.A0d = new InterfaceC3175Ab[0];
        this.A0e = new ByteBuffer[0];
        this.A0l = new ArrayDeque();
    }

    public C3765Xy(AU r2, InterfaceC3175Ab[] r3) {
        this(r2, r3, false);
    }

    public C3765Xy(AU r2, InterfaceC3175Ab[] r3, boolean r4) {
        this(r2, new Y0(r3), r4);
    }

    public static int A00(int r4, ByteBuffer r5) {
        if (r4 == 7) goto L7;
        if (r4 == 8) goto L7;
        if (r4 != 5) goto L13;
        return AQ.A00();
    L13:
        if (r4 != 6) goto L21;
        int r3 = AQ.A03(r5);
        String[] r2 = A0s;
        if (r2[2].charAt(5) != r2[7].charAt(5)) goto L17;
        String[] r6 = A0s;
        r6[4] = "kQJQgIYBfsXVI0BXiDfXFh8Y0v";
        r6[5] = "xmKGBElaJ1P1UFLQWjzE2KvoVx";
        return r3;
    L17:
        throw new RuntimeException();
    L21:
        if (r4 != 14) goto L28;
        int r1 = AQ.A02(r5);
        if (r1 != (-1)) goto L26;
        return 0;
    L26:
        int syncframeOffset = AQ.A04(r5, r1);
        return syncframeOffset * 16;
    L28:
        throw new IllegalStateException(A0I(84, 27, 113) + r4);
    L7:
        return B1.A00(r5);
    }

    public static int A01(AudioTrack r1, ByteBuffer r2, int r3) {
        return r1.write(r2, r3, 1);
    }

    private int A02(AudioTrack r6, ByteBuffer r7, int r8, long r9) {
        if (this.A0S != null) goto L6;
        ByteBuffer r1 = ByteBuffer.allocate(16);
        this.A0S = r1;
        r1.order(ByteOrder.BIG_ENDIAN);
        this.A0S.putInt(1431633921);
    L6:
        if (this.A03 != 0) goto L8;
        this.A0S.putInt(4, r8);
        this.A0S.putLong(8, 1000 * r9);
        this.A0S.position(0);
        this.A03 = r8;
    L8:
        int r3 = this.A0S.remaining();
        String[] r2 = A0s;
        String r4 = r2[4];
        String r0 = r2[5];
        if (r4.length() != r0.length()) goto L11;
        String[] r5 = A0s;
        r5[6] = "ZxHEhXNaRaOeicOuVS0y7eKtBmJV15x7";
        r5[0] = "lpmrRXkhPpBf5A8LovnLhyOg75mNhzFm";
        if (r3 <= 0) goto L20;
        int avSyncHeaderBytesRemaining = r6.write(this.A0S, r3, 1);
        if (avSyncHeaderBytesRemaining >= 0) goto L18;
        this.A03 = 0;
        return avSyncHeaderBytesRemaining;
    L18:
        if (avSyncHeaderBytesRemaining >= r3) goto L20;
        return 0;
    L20:
        int r10 = A01(r6, r7, r8);
        if (r10 >= 0) goto L28;
        this.A03 = 0;
        String[] r11 = A0s;
        String r12 = r11[6];
        String r13 = r11[0];
        int r14 = r12.charAt(5);
        int avSyncHeaderBytesRemaining2 = r13.charAt(5);
        if (r14 != avSyncHeaderBytesRemaining2) goto L25;
        String[] r15 = A0s;
        r15[6] = "98oBXXwj84JUUigMvdtlS6TYqH9EDAiG";
        r15[0] = "VyAxkX5UR8Pe4wLdxiezRSIVcQQDizsa";
        return r10;
    L25:
        throw new RuntimeException();
    L28:
        int avSyncHeaderBytesRemaining3 = this.A03;
        this.A03 = avSyncHeaderBytesRemaining3 - r10;
        return r10;
    L11:
        throw new RuntimeException();
    }

    private long A03() {
        if (this.A0X == false) goto L7;
        return this.A0J / ((long) this.A0B);
    L7:
        return this.A0I;
    }

    private long A04() {
        if (this.A0X == false) goto L7;
        return this.A0L / ((long) this.A09);
    L7:
        return this.A0K;
    }

    private long A05(long r3) {
        return A08(this.A0j.A80()) + r3;
    }

    private long A06(long r6) {
        C3199Az r3 = null;
    L4:
        if (this.A0l.isEmpty() == true) goto L12;
        C3199Az checkpoint = this.A0l.getFirst();
        if (r6 < C3199Az.A00(checkpoint)) goto L12;
        C3199Az r4 = this.A0l.remove();
        String[] r2 = A0s;
        String r1 = r2[1];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L10;
        String[] r5 = A0s;
        r5[1] = "EqLX22Mle1kVg1sX5ZT6YkRLc5f35";
        r5[3] = "gdY2b1urbXezKivfsFNrjnMWNzK4t";
        r3 = r4;
        goto L4
    L10:
        throw new RuntimeException();
    L12:
        if (r3 == null) goto L15;
        this.A0P = C3199Az.A02(r3);
        this.A0G = C3199Az.A00(r3);
        this.A0F = C3199Az.A01(r3) - this.A0H;
    L15:
        if (this.A0P.A01 != 1.0f) goto L19;
        return (this.A0F + r6) - this.A0G;
    L19:
        if (this.A0l.isEmpty() == false) goto L23;
        return this.A0F + this.A0j.A7O(r6 - this.A0G);
    L23:
        return this.A0F + IF.A0C(r6 - this.A0G, this.A0P.A01);
    }

    private long A07(long r5) {
        return (((long) this.A0A) * r5) / 1000000;
    }

    private long A08(long r5) {
        return (1000000 * r5) / ((long) this.A0A);
    }

    private long A09(long r5) {
        return (1000000 * r5) / ((long) this.A06);
    }

    public static /* synthetic */ long A0A(C3765Xy r1) {
        return r1.A0E;
    }

    public static /* synthetic */ long A0B(C3765Xy r1) {
        return r1.A03();
    }

    public static /* synthetic */ long A0C(C3765Xy r1) {
        return r1.A04();
    }

    private AudioTrack A0D() {
        if (this.A0b == false) goto L10;
        AudioAttributes r2 = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    L5:
        AudioFormat r3 = new AudioFormat.Builder().setChannelMask(this.A07).setEncoding(this.A08).setSampleRate(this.A0A).build();
        int audioSessionId = this.A01;
        if (audioSessionId != 0) goto L8;
        audioSessionId = 0;
    L8:
        return new AudioTrack(r2, r3, this.A02, 1, audioSessionId);
    L10:
        r2 = this.A0Q.A00();
        goto L5
    }

    private AudioTrack A0E() throws C3185Al {
        if (IF.A02 < 21) goto L8;
        AudioTrack r1 = A0D();
    L5:
        int r4 = r1.getState();
        if (r4 != 1) goto L16;
        return r1;
    L16:
        r1.release();     // Catch: Exception -> L15
    L14:
        throw new C3185Al(r4, this.A0A, this.A07, this.A02);
    L8:
        int r2 = IF.A03(this.A0Q.A03);
        int streamType = this.A01;
        if (streamType != 0) goto L11;
        r1 = new AudioTrack(r2, this.A0A, this.A07, this.A08, this.A02, 1);
        goto L5
    L11:
        r1 = new AudioTrack(r2, this.A0A, this.A07, this.A08, this.A02, 1, this.A01);
        goto L5
    }

    public static /* synthetic */ ConditionVariable A0G(C3765Xy r0) {
        return r0.A0f;
    }

    public static /* synthetic */ InterfaceC3186Am A0H(C3765Xy r0) {
        return r0.A0R;
    }

    private void A0J() {
        int r2 = 0;
    L3:
        InterfaceC3175Ab[] r1 = this.A0d;
        int i = r1.length;
        if (r2 >= i) goto L6;
        InterfaceC3175Ab r0 = r1[r2];
        r0.flush();
        this.A0e[r2] = r0.A7W();
        r2 = r2 + 1;
        goto L3
    }

    private void A0K() throws C3185Al {
        this.A0f.block();
        AudioTrack r0 = A0E();
        this.A0M = r0;
        int r2 = r0.getAudioSessionId();
        if (A0p == true) goto L5;
    L14:
        int audioSessionId = this.A01;
        if (audioSessionId == r2) goto L20;
        this.A01 = r2;
        InterfaceC3186Am r1 = this.A0R;
        if (r1 == null) goto L20;
        r1.AAs(r2);
    L20:
        if (this.A0V == false) goto L24;
        C31719x r3 = this.A0j.A3b(this.A0P);
    L22:
        this.A0P = r3;
        A0N();
        C3194Au r4 = this.A0h;
        AudioTrack r5 = this.A0M;
        int r6 = this.A08;
        int r7 = this.A09;
        int audioSessionId2 = this.A02;
        r4.A0G(r5, r6, r7, audioSessionId2);
        A0M();
        return;
    L24:
        r3 = C31719x.A04;
        goto L22
    L5:
        if (IF.A02 >= 21) goto L14;
        AudioTrack r8 = this.A0N;
        if (r8 == null) goto L12;
        int audioSessionId3 = r8.getAudioSessionId();
        if (r2 == audioSessionId3) goto L12;
        A0L();
    L12:
        if (this.A0N != null) goto L14;
        this.A0N = A0F(r2);
        goto L14
    }

    private void A0L() {
        if (this.A0N != null) goto L5;
        return;
    L5:
        AudioTrack r1 = this.A0N;
        this.A0N = null;
        new C3196Aw(this, r1).start();
    }

    private void A0M() {
        if (A0U() == true) goto L6;
        return;
    L6:
        if (IF.A02 < 21) goto L8;
        A0Q(this.A0M, this.A00);
        return;
    L8:
        AudioTrack r3 = this.A0M;
        String[] r2 = A0s;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L11;
        String[] r4 = A0s;
        r4[2] = "RUPACOvpiKp7bcWaTWyqVFSR7GtEantX";
        r4[7] = "RzQzoOWLdvYkkdkBCtRhC7yU7hWBsadG";
        A0R(r3, this.A00);
        return;
    L11:
        throw new RuntimeException();
    }

    private void A0N() {
        ArrayList r5 = new ArrayList();
        InterfaceC3175Ab[] r4 = A0V();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        InterfaceC3175Ab r1 = r4[r2];
        if (r1.A8w() == false) goto L8;
        r5.add(r1);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        r1.flush();
        goto L7
    L9:
        int count = r5.size();
        this.A0d = (InterfaceC3175Ab[]) r5.toArray(new InterfaceC3175Ab[count]);
        this.A0e = new ByteBuffer[count];
        A0J();
    }

    private void A0P(long r7) throws C3187An {
        int r4 = this.A0d.length;
        int r3 = r4;
    L3:
        if (r3 < 0) goto L23;
        if (r3 <= 0) goto L19;
        int count = r3 - 1;
        ByteBuffer input = this.A0e[count];
    L6:
        if (r3 == r4) goto L7;
        InterfaceC3175Ab r0 = this.A0d[r3];
        r0.AEF(input);
        ByteBuffer r1 = r0.A7W();
        this.A0e[r3] = r1;
        if (r1.hasRemaining() == false) goto L8;
        r3 = r3 + 1;
    L8:
        boolean r5 = input.hasRemaining();
        String[] r2 = A0s;
        String r6 = r2[4];
        String r8 = r2[5];
        int index = r6.length();
        int count2 = r8.length();
        if (index != count2) goto L11;
        String[] r9 = A0s;
        r9[2] = "GvJ2yOfBgit1iG3ukbpo3ztMvZtxyKui";
        r9[7] = "YNNwMOgGE9szKpvyLkHk1WmQlE5xjnt7";
        if (r5 == true) goto L14;
        r3 = r3 - 1;
        goto L3
    L14:
        return;
    L11:
        throw new RuntimeException();
    L7:
        A0S(input, r7);
        goto L8
    L19:
        input = this.A0T;
        if (input != null) goto L6;
        input = InterfaceC3175Ab.A00;
        goto L6
    }

    public static void A0Q(AudioTrack r0, float r1) {
        r0.setVolume(r1);
    }

    public static void A0R(AudioTrack r0, float r1) {
        r0.setStereoVolume(r1, r1);
    }

    private void A0S(ByteBuffer r12, long r13) throws C3187An {
        if (r12.hasRemaining() == true) goto L5;
        return;
    L5:
        ByteBuffer r3 = this.A0U;
        String[] r2 = A0s;
        if (r2[2].charAt(5) != r2[7].charAt(5)) goto L8;
        String[] r4 = A0s;
        r4[1] = "Y8Mrx0I9TdYWTjTrSbpDFDKjoXuQO";
        r4[3] = "wRs1O0frPXGaUer72uaPv4p6RCTih";
        boolean r5 = true;
        if (r3 == null) goto L39;
        if (r3 != r12) goto L38;
        boolean r0 = true;
    L13:
        AbstractC3336Ha.A03(r0);
    L14:
        int r8 = r12.remaining();
        int r6 = 0;
        if (IF.A02 >= 21) goto L32;
        int r1 = this.A0h.A0B(this.A0L);
        if (r1 <= 0) goto L21;
        r6 = this.A0M.write(this.A0c, this.A0C, Math.min(r8, r1));
        if (r6 <= 0) goto L21;
        this.A0C += r6;
        r12.position(r12.position() + r6);
    L21:
        this.A0E = SystemClock.elapsedRealtime();
        if (r6 < 0) goto L48;
        boolean r7 = this.A0X;
        if (r7 == false) goto L26;
        this.A0L += (long) r6;
    L26:
        if (r6 != r8) goto L49;
        if (r7 == true) goto L29;
        this.A0K += (long) this.A05;
    L29:
        this.A0U = null;
        return;
    L49:
        return;
    L48:
        throw new C3187An(r6);
    L32:
        if (this.A0b == true) goto L34;
        r6 = A01(this.A0M, r12, r8);
        goto L21
    L34:
        if (r13 == (-9223372036854775807L)) goto L36;
    L35:
        AbstractC3336Ha.A04(r5);
        r6 = A02(this.A0M, r12, r8, r13);
        goto L21
    L36:
        r5 = false;
        goto L35
    L38:
        r0 = false;
        goto L13
    L39:
        this.A0U = r12;
        if (IF.A02 >= 21) goto L14;
        int bytesWritten = r12.remaining();
        byte[] r9 = this.A0c;
        if (r9 != null) goto L44;
    L45:
        this.A0c = new byte[bytesWritten];
    L46:
        int r10 = r12.position();
        r12.get(this.A0c, 0, bytesWritten);
        r12.position(r10);
        this.A0C = 0;
        goto L14
    L44:
        if (r9.length >= bytesWritten) goto L46;
    L8:
        throw new RuntimeException();
    }

    private boolean A0T() throws C3187An {
        boolean r8 = false;
        if (this.A04 != (-1)) goto L8;
        boolean audioProcessorNeedsEndOfStream = this.A0Z;
        if (audioProcessorNeedsEndOfStream == false) goto L17;
        int r0 = 0;
    L7:
        this.A04 = r0;
        r8 = true;
        goto L8
    L17:
        r0 = this.A0d.length;
    L8:
        int r5 = this.A04;
        InterfaceC3175Ab[] r4 = this.A0d;
        if (r5 >= r4.length) goto L18;
        InterfaceC3175Ab r1 = r4[r5];
        if (r8 == false) goto L13;
        r1.AEE();
    L13:
        A0P(-9223372036854775807L);
        boolean audioProcessorNeedsEndOfStream2 = r1.A91();
        if (audioProcessorNeedsEndOfStream2 == false) goto L15;
        r8 = true;
        this.A04++;
        goto L8
    L15:
        return false;
    L18:
        ByteBuffer r2 = this.A0U;
        if (r2 == null) goto L23;
        A0S(r2, -9223372036854775807L);
        if (this.A0U == null) goto L23;
        return false;
    L23:
        this.A04 = -1;
        return true;
    }

    private boolean A0U() {
        if (this.A0M == null) goto L6;
        return true;
    L6:
        return false;
    }

    private InterfaceC3175Ab[] A0V() {
        if (this.A0a == false) goto L7;
        return this.A0n;
    L7:
        return this.A0o;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void A59() {
        if (this.A0b == false) goto L6;
        this.A0b = false;
        this.A01 = 0;
        reset();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void A5W(int r6) {
        if (IF.A02 < 21) goto L11;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        if (this.A0b == false) goto L14;
        int r3 = this.A01;
        String[] r2 = A0s;
        String r1 = r2[1];
        String r4 = r2[3];
        if (r1.length() != r4.length()) goto L10;
        String[] r5 = A0s;
        r5[2] = "PS7IBOM7NZDOoVGPPjdQOv1dv3IkizxK";
        r5[7] = "jjqtzOvKeeqNL4elNx3MZRV4owozeHXU";
        if (r3 != r6) goto L14;
        return;
    L10:
        throw new RuntimeException();
    L14:
        this.A0b = true;
        this.A01 = r6;
        reset();
        return;
    L11:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final long A6e(boolean r5) {
        if (A0U() == true) goto L5;
        return Long.MIN_VALUE;
    L5:
        if (this.A0D == 0) goto L10;
        long r2 = this.A0h.A0C(r5);
        long positionUs = A04();
        long positionUs2 = Math.min(r2, A08(positionUs));
        return this.A0H + A05(A06(positionUs2));
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final C31719x A7h() {
        return this.A0P;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final boolean A8R(ByteBuffer r20, long r21) throws C3185Al, C3187An {
        ByteBuffer r0 = this.A0T;
        if (r0 == null) goto L5;
        if (r20 == r0) goto L5;
        boolean r1 = false;
    L6:
        AbstractC3336Ha.A03(r1);
        boolean r3 = A0U();
        String[] r2 = A0s;
        if (r2[4].length() != r2[5].length()) goto L9;
        String[] r4 = A0s;
        r4[6] = "RcCB0XsFwDDOAw3euoH2B524NJP5PtQP";
        r4[0] = "S6sRDXDIUBrBns4w0IFsbKHJgfJaiswv";
        if (r3 == true) goto L17;
        A0K();
        if (this.A0Y == false) goto L17;
        AE2();
    L17:
        if (this.A0h.A0L(A04()) == true) goto L19;
        return false;
    L19:
        ByteBuffer r5 = this.A0T;
        String r10 = A0I(6, 10, 25);
        if (r5 != null) goto L45;
        if (r20.hasRemaining() == true) goto L25;
        return true;
    L25:
        if (this.A0X == true) goto L32;
        if (this.A05 != 0) goto L32;
        int r6 = A00(this.A08, r20);
        this.A05 = r6;
        if (r6 != 0) goto L32;
        return true;
    L32:
        if (this.A0O == null) goto L38;
        if (A0T() == true) goto L36;
        return false;
    L36:
        C31719x r7 = this.A0O;
        this.A0O = null;
        this.A0l.add(new C3199Az(this.A0j.A3b(r7), Math.max(0, r21), A08(A04()), null));
        A0N();
    L38:
        if (this.A0D != 0) goto L53;
        this.A0H = Math.max(0, r21);
        this.A0D = 1;
    L41:
        if (this.A0X == false) goto L52;
        this.A0J += (long) r20.remaining();
    L43:
        this.A0T = r20;
        goto L45
    L52:
        this.A0I += (long) this.A05;
        goto L43
    L53:
        long expectedPresentationTimeUs = this.A0H + A09(A03());
        if (this.A0D != 1) goto L59;
        if (Math.abs(expectedPresentationTimeUs - r21) <= 200000) goto L59;
        Log.e(r10, A0I(16, 33, 97) + expectedPresentationTimeUs + A0I(0, 6, 7) + r21 + A0I(138, 1, 79));
        this.A0D = 2;
    L59:
        if (this.A0D != 2) goto L41;
        this.A0H += r21 - expectedPresentationTimeUs;
        this.A0D = 1;
        InterfaceC3186Am r8 = this.A0R;
        if (r8 == null) goto L41;
        r8.ACg();
    L45:
        if (this.A0Z == false) goto L51;
        A0P(r21);
    L48:
        if (this.A0T.hasRemaining() == true) goto L64;
        this.A0T = null;
        return true;
    L64:
        if (this.A0h.A0K(A04()) == false) goto L67;
        Log.w(r10, A0I(55, 29, 22));
        reset();
        return true;
    L67:
        return false;
    L51:
        A0S(this.A0T, r21);
        goto L48
    L9:
        throw new RuntimeException();
    L5:
        r1 = true;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void A8U() {
        if (this.A0D != 1) goto L6;
        this.A0D = 2;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final boolean A8Z() {
        if (A0U() == false) goto L8;
        boolean r3 = this.A0h.A0J(A04());
        String[] r2 = A0s;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L7;
        String[] r4 = A0s;
        r4[4] = "9qaAbWK7Rz0EURQ8gVPoKZJ79p";
        r4[5] = "PQsLZF4zdgMsSCMdKk30KO6aPE";
        if (r3 == false) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final boolean A90(int r4) {
        if (IF.A0c(r4) == true) goto L5;
        AU r0 = this.A0g;
        if (r0 != null) goto L13;
    L15:
        return false;
    L13:
        if (r0.A04(r4) == false) goto L15;
        return true;
    L5:
        if (r4 == 4) goto L7;
        return true;
    L7:
        if (IF.A02 >= 21) goto L16;
        return false;
    L16:
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final boolean A91() {
        if (A0U() == true) goto L5;
    L8:
        return true;
    L5:
        if (this.A0W == true) goto L7;
    L10:
        return false;
    L7:
        if (A8Z() == true) goto L10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void AE2() {
        this.A0Y = true;
        if (A0U() == false) goto L6;
        this.A0h.A0E();
        this.A0M.play();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void AE3() throws C3187An {
        if (this.A0W == false) goto L5;
        return;
    L5:
        if (A0U() == true) goto L8;
        return;
    L8:
        if (A0T() == false) goto L16;
        this.A0h.A0F(A04());
        String[] r2 = A0s;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L12;
        String[] r3 = A0s;
        r3[1] = "3Beu4rQqJml6K6p71ugtSnl6z4kve";
        r3[3] = "vTiWK9GhFZyDb3TQGI4eNztci47gx";
        this.A0M.stop();
        this.A03 = 0;
        this.A0W = true;
        return;
    L12:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void AEV() {
        reset();
        A0L();
        InterfaceC3175Ab[] r3 = this.A0o;
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        r3[r1].reset();
        r1 = r1 + 1;
        goto L3
    L5:
        InterfaceC3175Ab[] r4 = this.A0n;
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        r4[r6].reset();
        r6 = r6 + 1;
        goto L6
    L8:
        this.A01 = 0;
        this.A0Y = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void AFs(AT r2) {
        if (this.A0Q.equals(r2) == false) goto L5;
        return;
    L5:
        this.A0Q = r2;
        if (this.A0b == false) goto L8;
        return;
    L8:
        reset();
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void AG4(InterfaceC3186Am r1) {
        this.A0R = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final C31719x AGA(C31719x r5) {
        if (A0U() == true) goto L5;
    L8:
        C31719x r3 = this.A0O;
        String[] r2 = A0s;
        String r1 = r2[6];
        String r4 = r2[0];
        if (r1.charAt(5) != r4.charAt(5)) goto L11;
        String[] r6 = A0s;
        r6[1] = "qknQOXr2sfI1wZbS1fFTxKCHwtwOF";
        r6[3] = "6hx8Cx11JAWA8IEiphxLzKnZtiWJj";
        if (r3 == null) goto L19;
    L14:
        boolean r7 = r5.equals(r3);
        String[] r8 = A0s;
        String r9 = r8[6];
        String r10 = r8[0];
        if (r9.charAt(5) != r10.charAt(5)) goto L17;
        String[] r11 = A0s;
        r11[4] = "rapNwYGl5aH6wSWwsREtxqAYY9";
        r11[5] = "Swk5nrnVyktI66zCHmEiilSuas";
        if (r7 == false) goto L25;
    L27:
        C31719x lastSetPlaybackParameters = this.A0P;
        return lastSetPlaybackParameters;
    L25:
        if (A0U() == false) goto L29;
        this.A0O = r5;
        goto L27
    L29:
        C31719x lastSetPlaybackParameters2 = this.A0j.A3b(r5);
        this.A0P = lastSetPlaybackParameters2;
        goto L27
    L17:
        throw new RuntimeException();
    L19:
        if (this.A0l.isEmpty() == true) goto L21;
        r3 = C3199Az.A02(this.A0l.getLast());
        goto L14
    L21:
        r3 = this.A0P;
        goto L14
    L11:
        throw new RuntimeException();
    L5:
        if (this.A0V == true) goto L8;
        C31719x r0 = C31719x.A04;
        this.A0P = r0;
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void pause() {
        this.A0Y = false;
        if (A0U() == true) goto L5;
        return;
    L5:
        if (this.A0h.A0I() == false) goto L13;
        AudioTrack r3 = this.A0M;
        String[] r2 = A0s;
        String r1 = r2[2];
        String r4 = r2[7];
        if (r1.charAt(5) != r4.charAt(5)) goto L9;
        String[] r5 = A0s;
        r5[2] = "3LzsBOqgGe30i16a9NIVlDJcub4Z4Vvr";
        r5[7] = "hMaFPO8QBdBmzyeIOXtEGbbLXROtxATQ";
        r3.pause();
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void reset() {
        if (A0U() == false) goto L19;
        this.A0J = 0;
        this.A0I = 0;
        this.A0L = 0;
        this.A0K = 0;
        this.A05 = 0;
        C31719x r0 = this.A0O;
        if (r0 == null) goto L11;
        this.A0P = r0;
        String[] r4 = A0s;
        String r1 = r4[2];
        String r5 = r4[7];
        if (r1.charAt(5) != r5.charAt(5)) goto L9;
        String[] r6 = A0s;
        r6[1] = "rnKZk3c8Taby0V4iUj7wGFJub43iz";
        r6[3] = "VEk4k7rPnS3kvq1QwagsAStWXQ6pG";
        this.A0O = null;
    L14:
        this.A0l.clear();
        this.A0F = 0;
        this.A0G = 0;
        this.A0T = null;
        this.A0U = null;
        A0J();
        this.A0W = false;
        this.A04 = -1;
        this.A0S = null;
        this.A03 = 0;
        this.A0D = 0;
        if (this.A0h.A0H() == false) goto L17;
        this.A0M.pause();
    L17:
        AudioTrack r2 = this.A0M;
        this.A0M = null;
        this.A0h.A0D();
        this.A0f.close();
        new C3195Av(this, r2).start();
        return;
    L9:
        throw new RuntimeException();
    L11:
        if (this.A0l.isEmpty() == true) goto L14;
        this.A0P = C3199Az.A02(this.A0l.getLast());
        goto L14
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3188Ao
    public final void setVolume(float r2) {
        if (this.A00 == r2) goto L6;
        this.A00 = r2;
        A0M();
        return;
    }
}
