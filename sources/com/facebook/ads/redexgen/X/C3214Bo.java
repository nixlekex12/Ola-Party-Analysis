package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$SelectionOverride;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3214Bo extends W6 {
    public static byte[] A02;
    public static String[] A03;
    public static final int[] A04 = null;
    public final InterfaceC3316Gf A00;
    public final AtomicReference<DefaultTrackSelector$Parameters> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TrackGroup r10, int[] r11, int r12, String r13, int r14, int r15, int r16, List<Integer> r17) {
        int r2 = 0;
        int r1 = 0;
    L4:
        if (r1 >= r17.size()) goto L9;
        int r0 = r17.get(r1).intValue();
        if (A0L(r10.A01(r0), r13, r11[r0], r12, r14, r15, r16) == false) goto L8;
        r2 = r2 + 1;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r2;
    }

    public static String A0C(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0E() {
        A02 = new byte[]{96, 123, 113};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0F(TrackGroup r10, int[] r11, int r12, String r13, int r14, int r15, int r16, List<Integer> r17) {
        int r1 = r17.size() - 1;
    L3:
        if (r1 < 0) goto L8;
        int r0 = r17.get(r1).intValue();
        if (A0L(r10.A01(r0), r13, r11[r0], r12, r14, r15, r16) == true) goto L7;
        r17.remove(r1);
    L7:
        r1 = r1 - 1;
        goto L3
    }

    static {
        A03 = new String[]{"x6AsNgj7kZHrnoNYywGy3amTsD0l", "S34B6ywREx44pNmlWPMRcx17PIA7Fyf2", "1XorlyLpztZAXiZGzmiFCBwFfMWU", "T5Z409y2ECpb8uf8T6KWShvwgb", "8Qiq8HU85lCoFhvN1dBY3zigvCratExc", "EyxqnSMNDXwhS4zpORn6ov", "S8xh7faol6xkg145s9aDIWkyvYFJ4njt", "Q6jD8cwEOZ"};
        A0E();
        A04 = new int[0];
    }

    public C3214Bo() {
        this(null);
    }

    public C3214Bo(InterfaceC3316Gf r3) {
        this.A00 = r3;
        this.A01 = new AtomicReference(DefaultTrackSelector$Parameters.A0J);
    }

    public static int A00(int r1, int r2) {
        if (r1 != (-1)) goto L7;
        if (r2 != (-1)) goto L10;
        return 0;
    L10:
        return -1;
    L7:
        if (r2 != (-1)) goto L12;
        return 1;
    L12:
        return r1 - r2;
    }

    public static int A01(int r0, int r1) {
        if (r0 <= r1) goto L5;
        return 1;
    L5:
        if (r1 <= r0) goto L7;
        return -1;
    L7:
        return 0;
    }

    public static /* synthetic */ int A02(int r0, int r1) {
        return A01(r0, r1);
    }

    public static int A04(TrackGroup r4, int[] r5, GW r6) {
        int r3 = 0;
        int r2 = 0;
    L3:
        int count = r4.A01;
        if (r2 >= count) goto L9;
        Format r1 = r4.A01(r2);
        int count2 = r5[r2];
        if (A0J(r1, count2, r6) == false) goto L8;
        r3 = r3 + 1;
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        return r3;
    }

    public static Point A05(boolean r1, int tempViewportWidth, int r3, int r4, int r5) {
        if (r1 == false) goto L10;
        boolean r2 = true;
        if (r4 <= r5) goto L14;
        boolean r0 = true;
    L6:
        if (tempViewportWidth <= r3) goto L13;
    L7:
        if (r0 == r2) goto L10;
        tempViewportWidth = r3;
        r3 = tempViewportWidth;
        goto L10
    L13:
        r2 = false;
        goto L7
    L14:
        r0 = false;
    L10:
        if ((r4 * r3) < (r5 * tempViewportWidth)) goto L16;
        return new Point(tempViewportWidth, IF.A04(tempViewportWidth * r5, r4));
    L16:
        return new Point(IF.A04(r3 * r4, r5), r3);
    }

    private final C3213Bn A06(int r11, TrackGroupArray r12, int[][] r13, DefaultTrackSelector$Parameters r14) throws C31519c {
        TrackGroup r6 = null;
        int r5 = 0;
        int trackIndex = 0;
        int groupIndex = 0;
    L4:
        if (groupIndex >= r12.A01) goto L27;
        TrackGroup r3 = r12.A01(groupIndex);
        if (A03[1].charAt(28) != 'F') goto L8;
        String[] r2 = A03;
        r2[2] = "1NYDqnXuXqFwXvhmhx1oqfe5tY82";
        r2[5] = "WKIyqdfHfHQHhajlNNxex4";
        int[] r0 = r13[groupIndex];
        int r1 = 0;
    L10:
        int selectedTrackIndex = r3.A01;
        if (r1 >= selectedTrackIndex) goto L26;
        if (A0H(r0[r1], r14.A0B) == false) goto L24;
        int selectedTrackIndex2 = r3.A01(r1).A0D;
        int r9 = 1;
        if ((selectedTrackIndex2 & 1) == 0) goto L25;
        int selectedTrackIndex3 = 1;
    L17:
        if (selectedTrackIndex3 == 0) goto L19;
        r9 = 2;
    L19:
        int selectedTrackIndex4 = r0[r1];
        if (A0H(selectedTrackIndex4, false) == false) goto L22;
        r9 = r9 + 1000;
    L22:
        if (r9 <= trackIndex) goto L24;
        r6 = r3;
        r5 = r1;
        trackIndex = r9;
        goto L24
    L25:
        selectedTrackIndex3 = 0;
    L24:
        r1 = r1 + 1;
        goto L10
    L26:
        groupIndex = groupIndex + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L27:
        if (r6 != null) goto L37;
        return null;
    L37:
        return new C3213Bn(r6, r5);
    }

    public static C3213Bn A07(TrackGroupArray r16, int[][] r17, DefaultTrackSelector$Parameters r18) {
        TrackGroup r12 = null;
        int trackIndex = 0;
        int r10 = 0;
        int r9 = -1;
        int r8 = -1;
        int groupIndex = 0;
    L4:
        if (groupIndex >= r16.A01) goto L72;
        TrackGroup r6 = r16.A01(groupIndex);
        List<Integer> r5 = A0D(r6, r18.A06, r18.A05, r18.A0F);
        int[] r15 = r17[groupIndex];
        int selectedTrackScore = 0;
    L6:
        int selectedTrackIndex = r6.A01;
        String[] r2 = A03;
        String r1 = r2[2];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L71;
        A03[0] = "lwqQHO";
        if (selectedTrackScore >= selectedTrackIndex) goto L69;
        if (A0H(r15[selectedTrackScore], r18.A0B) == false) goto L34;
        Format r3 = r6.A01(selectedTrackScore);
        boolean r14 = r5.contains(Integer.valueOf(selectedTrackScore));
        String[] r4 = A03;
        String r7 = r4[2];
        String r11 = r4[5];
        if (r7.length() == r11.length()) goto L65;
        A03[6] = "SiU1QSN6MQFkL93X4OOrhG4pGOhEurBM";
        if (r14 == false) goto L68;
    L16:
        int r13 = r3.A0F;
        String[] r19 = A03;
        String r20 = r19[3];
        String r21 = r19[7];
        if (r20.length() == r21.length()) goto L71;
        A03[1] = "4KlbdBkqrnIgKSOErHym9NPyt3h5FUou";
        if (r13 == (-1)) goto L23;
        if (r3.A0F > r18.A03) goto L68;
    L23:
        if (r3.A08 == (-1)) goto L27;
        if (r3.A08 > r18.A02) goto L68;
    L27:
        if (r3.A04 != (-1)) goto L29;
    L30:
        int trackScore = 1;
    L31:
        if (trackScore == 0) goto L33;
    L35:
        if (trackScore == 0) goto L64;
        int r22 = 2;
    L37:
        boolean r23 = A0H(r15[selectedTrackScore], false);
        if (r23 == false) goto L40;
        r22 = r22 + 1000;
    L40:
        if (r22 <= r10) goto L63;
        int comparisonResult = 1;
    L42:
        if (r22 == r10) goto L44;
    L48:
        if (comparisonResult == 0) goto L34;
        r12 = r6;
        trackIndex = selectedTrackScore;
        r10 = r22;
        r9 = r3.A04;
        r8 = r3.A0E();
        goto L34
    L44:
        if (r18.A0D == true) goto L46;
        int formatPixelCount = r3.A0E();
        if (formatPixelCount == r8) goto L58;
        int formatPixelCount2 = A00(formatPixelCount, r8);
    L54:
        if (r23 == false) goto L60;
        if (trackScore == 0) goto L60;
        if (formatPixelCount2 <= 0) goto L59;
        comparisonResult = 1;
        goto L48
    L59:
        comparisonResult = 0;
    L60:
        if (formatPixelCount2 >= 0) goto L62;
        comparisonResult = 1;
        goto L48
    L62:
        comparisonResult = 0;
        goto L48
    L58:
        int comparisonResult2 = r3.A04;
        formatPixelCount2 = A00(comparisonResult2, r9);
        goto L54
    L46:
        if (A00(r3.A04, r9) >= 0) goto L50;
        comparisonResult = 1;
        goto L48
    L50:
        comparisonResult = 0;
        goto L48
    L63:
        comparisonResult = 0;
        goto L42
    L64:
        r22 = 1;
        goto L37
    L33:
        if (r18.A0C == true) goto L35;
    L29:
        if (r3.A04 <= r18.A01) goto L30;
    L68:
        trackScore = 0;
        goto L31
    L65:
        String[] r24 = A03;
        r24[2] = "DpIh5EonHVTuVHRer6KDIMhApdM7";
        r24[5] = "CmkW9iHHxPPPILgrY4olMD";
        if (r14 == false) goto L68;
    L34:
        selectedTrackScore = selectedTrackScore + 1;
        goto L6
    L69:
        groupIndex = groupIndex + 1;
    L71:
        throw new RuntimeException();
    L72:
        if (r12 != null) goto L84;
        return null;
    L84:
        return new C3213Bn(r12, trackIndex);
    }

    private final C3213Bn A08(TrackGroupArray r15, int[][] r16, DefaultTrackSelector$Parameters r17) throws C31519c {
        TrackGroup r7 = null;
        int r6 = 0;
        int r8 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r15.A01) goto L43;
        TrackGroup r4 = r15.A01(r5);
        int[] r13 = r16[r5];
        int r3 = 0;
    L7:
        if (r3 >= r4.A01) goto L42;
        if (A0H(r13[r3], r17.A0B) == false) goto L29;
        Format r1 = r4.A01(r3);
        int r2 = r1.A0D & (r17.A00 ^ (-1));
        boolean r12 = true;
        if ((r2 & 1) == 0) goto L41;
        boolean r11 = true;
    L14:
        if ((r2 & 2) == 0) goto L40;
    L15:
        boolean r9 = A0K(r1, r17.A08);
        if (r9 == false) goto L18;
    L21:
        if (r11 == false) goto L30;
        int r10 = 8;
    L23:
        int r14 = r10 + (r9 ? 1 : 0);
    L25:
        if (A0H(r13[r3], false) == false) goto L27;
        r14 = r14 + 1000;
    L27:
        if (r14 <= r8) goto L29;
        r7 = r4;
        r6 = r3;
        r8 = r14;
        goto L29
    L30:
        if (r12 == true) goto L32;
        r10 = 6;
        goto L23
    L32:
        r10 = 4;
        goto L23
    L18:
        if (r17.A0E == true) goto L20;
    L33:
        if (r11 == false) goto L35;
        r14 = 3;
        goto L25
    L35:
        if (r12 == false) goto L29;
        if (A0K(r1, r17.A07) == false) goto L39;
        r14 = 2;
        goto L25
    L39:
        r14 = 1;
        goto L25
    L20:
        if (A0I(r1) == false) goto L33;
    L40:
        r12 = false;
        goto L15
    L41:
        r11 = false;
    L29:
        r3 = r3 + 1;
        goto L7
    L42:
        r5 = r5 + 1;
        goto L4
    L43:
        if (r7 != null) goto L53;
        return null;
    L53:
        return new C3213Bn(r7, r6);
    }

    public static InterfaceC3317Gg A09(TrackGroupArray r14, int[][] r15, int r16, DefaultTrackSelector$Parameters r17, InterfaceC3316Gf r18) throws C31519c {
        if (r17.A0A == false) goto L19;
        int r7 = 24;
    L6:
        if (r17.A09 == true) goto L8;
    L18:
        boolean r6 = false;
    L10:
        int r3 = 0;
    L12:
        if (r3 >= r14.A01) goto L20;
        TrackGroup r4 = r14.A01(r3);
        int[] r1 = A0O(r4, r15[r3], r6, r7, r17.A03, r17.A02, r17.A01, r17.A06, r17.A05, r17.A0F);
        if (r1.length > 0) goto L16;
        r3 = r3 + 1;
        goto L12
    L16:
        return ((InterfaceC3316Gf) AbstractC3336Ha.A01(r18)).A4o(r4, r1);
    L20:
        return null;
    L8:
        if ((r16 & r7) == 0) goto L18;
        r6 = true;
        goto L10
    L19:
        r7 = 16;
        goto L6
    }

    private final InterfaceC3317Gg A0A(TrackGroupArray r11, int[][] r12, int r13, DefaultTrackSelector$Parameters r14, InterfaceC3316Gf r15) throws C31519c {
        int groupIndex = -1;
        int r5 = -1;
        GX trackScore = null;
        int r7 = 0;
    L3:
        int selectedTrackIndex = r11.A01;
        if (r7 >= selectedTrackIndex) goto L18;
        TrackGroup r6 = r11.A01(r7);
        int[] r9 = r12[r7];
        int r4 = 0;
    L6:
        int selectedTrackIndex2 = r6.A01;
        if (r4 >= selectedTrackIndex2) goto L16;
        int selectedGroupIndex = r9[r4];
        if (A0H(selectedGroupIndex, r14.A0B) == false) goto L15;
        Format r2 = r6.A01(r4);
        int selectedTrackIndex3 = r9[r4];
        GX r1 = new GX(r2, r14, selectedTrackIndex3);
        if (trackScore == null) goto L14;
        int selectedTrackIndex4 = r1.A00(trackScore);
        if (selectedTrackIndex4 <= 0) goto L15;
    L14:
        r5 = r7;
        groupIndex = r4;
        trackScore = r1;
    L15:
        r4 = r4 + 1;
        goto L6
    L16:
        r7 = r7 + 1;
        goto L3
    L18:
        if (r5 != (-1)) goto L21;
        return null;
    L21:
        TrackGroup r3 = r11.A01(r5);
        if (r14.A0D == true) goto L29;
        if (r15 == null) goto L29;
        int[] r8 = A0N(r3, r12[r5], r14.A09);
        int selectedTrackIndex5 = r8.length;
        if (selectedTrackIndex5 <= 0) goto L29;
        return r15.A4o(r3, r8);
    L29:
        return new C3213Bn(r3, groupIndex);
    }

    private final InterfaceC3317Gg A0B(TrackGroupArray r3, int[][] r4, int r5, DefaultTrackSelector$Parameters r6, InterfaceC3316Gf r7) throws C31519c {
        InterfaceC3317Gg r1 = null;
        if (r6.A0D == true) goto L6;
        if (r7 == null) goto L6;
        r1 = A09(r3, r4, r5, r6, r7);
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return A07(r3, r4, r6);
    }

    public static List<Integer> A0D(TrackGroup r10, int r11, int r12, boolean r13) {
        ArrayList r4 = new ArrayList(r10.A01);
        int i = 0;
    L4:
        if (i >= r10.A01) goto L7;
        r4.add(Integer.valueOf(i));
        i = i + 1;
        goto L4
    L7:
        if (r11 == Integer.MAX_VALUE) goto L9;
        if (r12 == Integer.MAX_VALUE) goto L9;
        int i2 = Integer.MAX_VALUE;
        int videoPixels = 0;
    L12:
        if (videoPixels >= r10.A01) goto L24;
        Format r9 = r10.A01(videoPixels);
        if (r9.A0F <= 0) goto L23;
        if (r9.A08 <= 0) goto L23;
        Point r8 = A05(r13, r11, r12, r9.A0F, r9.A08);
        int r5 = r9.A0F * r9.A08;
        if (r9.A0F < ((int) (r8.x * 0.98f))) goto L23;
        if (r9.A08 < ((int) (r8.y * 0.98f))) goto L23;
        if (r5 >= i2) goto L23;
        i2 = r5;
    L23:
        videoPixels = videoPixels + 1;
        goto L12
    L24:
        if (i2 == Integer.MAX_VALUE) goto L32;
        int maxVideoPixelsToRetain = r4.size() - 1;
    L26:
        if (maxVideoPixelsToRetain < 0) goto L32;
        int i3 = r10.A01(((Integer) r4.get(maxVideoPixelsToRetain)).intValue()).A0E();
        if (i3 == (-1)) goto L30;
        if (i3 > i2) goto L30;
    L31:
        maxVideoPixelsToRetain = maxVideoPixelsToRetain - 1;
    L30:
        r4.remove(maxVideoPixelsToRetain);
    L32:
        return r4;
    L9:
        return r4;
    }

    public static void A0G(C3315Ge r10, int[][][] r11, AB[] r12, InterfaceC3317Gg[] r13, int r14) {
        if (r14 != 0) goto L4;
        return;
    L4:
        int r7 = -1;
        int r6 = -1;
        boolean r9 = true;
        int r8 = 0;
    L5:
        int tunnelingAudioRendererIndex = r10.A00();
        boolean r5 = true;
        if (r8 >= tunnelingAudioRendererIndex) goto L17;
        int i = r10.A01(r8);
        InterfaceC3317Gg r2 = r13[r8];
        if (i != 1) goto L10;
    L11:
        if (r2 == null) goto L28;
        if (A0M(r11[r8], r10.A02(r8), r2) == false) goto L28;
        if (i != 1) goto L25;
        if (r7 != (-1)) goto L16;
        r7 = r8;
        goto L28
    L16:
        r9 = false;
        goto L17
    L25:
        if (r6 != (-1)) goto L26;
        r6 = r8;
        goto L28
    L26:
        r9 = false;
    L28:
        r8 = r8 + 1;
        goto L5
    L10:
        if (i != 2) goto L28;
    L17:
        if (r7 == (-1)) goto L23;
        if (r6 == (-1)) goto L23;
    L20:
        if ((r9 & r5) == false) goto L37;
        AB r0 = new AB(r14);
        r12[r7] = r0;
        r12[r6] = r0;
        return;
    L37:
        return;
    L23:
        r5 = false;
        goto L20
    }

    public static boolean A0H(int r1, boolean r2) {
        int r3 = r1 & 7;
        if (r3 == 4) goto L7;
        if (r2 == true) goto L6;
    L9:
        return false;
    L6:
        if (r3 != 3) goto L9;
    L7:
        return true;
    }

    public static boolean A0I(Format r3) {
        if (TextUtils.isEmpty(r3.A0N) == false) goto L5;
    L6:
        return true;
    L5:
        if (A0K(r3, A0C(0, 3, 97)) == true) goto L6;
        return false;
    }

    public static boolean A0J(Format r5, int r6, GW r7) {
        if (A0H(r6, false) == true) goto L5;
        return false;
    L5:
        if (r5.A05 == r7.A00) goto L7;
        return false;
    L7:
        if (r5.A0C != r7.A01) goto L20;
        String r4 = r7.A02;
        String[] r2 = A03;
        String r1 = r2[3];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L17;
        A03[4] = "Z4TnxuroRrU42RhZWOmYjmwLcPTU1MVO";
        if (r4 != null) goto L13;
    L14:
        return true;
    L13:
        if (TextUtils.equals(r7.A02, r5.A0O) == true) goto L14;
        return false;
    L17:
        throw new RuntimeException();
    L20:
        return false;
    }

    public static boolean A0K(Format r2, String r3) {
        if (r3 == null) goto L7;
        boolean r4 = TextUtils.equals(r3, IF.A0L(r2.A0N));
        if (A03[1].charAt(28) != 'F') goto L6;
        A03[6] = "X09dGmvImKzkjml92Go2OBGPrO7s8ElS";
        if (r4 == false) goto L7;
        return true;
    L6:
        throw new RuntimeException();
    L7:
        return false;
    }

    public static boolean A0L(Format r6, String r7, int r8, int r9, int r10, int r11, int r12) {
        if (A0H(r8, false) == true) goto L5;
        return false;
    L5:
        if ((r8 & r9) == 0) goto L28;
        if (r7 == null) goto L10;
        if (IF.A0g(r6.A0O, r7) == true) goto L10;
        return false;
    L10:
        if (r6.A0F != (-1)) goto L12;
    L13:
        int r5 = r6.A08;
        String[] r2 = A03;
        String r1 = r2[2];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L26;
        A03[4] = "SWfcLm8XXzRqeXuobK6MjvAJ3gvDaDv7";
        if (r5 == (-1)) goto L20;
        if (r6.A08 <= r11) goto L20;
        return false;
    L20:
        if (r6.A04 != (-1)) goto L22;
    L23:
        return true;
    L22:
        if (r6.A04 <= r12) goto L23;
        return false;
    L26:
        throw new RuntimeException();
    L12:
        if (r6.A0F <= r10) goto L13;
        return false;
    L28:
        return false;
    }

    public static boolean A0M(int[][] r5, TrackGroupArray r6, InterfaceC3317Gg r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        int r3 = r6.A00(r7.A8A());
        int i = 0;
    L7:
        if (i >= r7.length()) goto L12;
        int trackGroupIndex = r5[r3][r7.A7C(i)] & 32;
        if (trackGroupIndex != 32) goto L10;
        i = i + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static int[] A0N(TrackGroup r10, int[] r11, boolean r12) {
        int r4 = 0;
        GW r9 = null;
        HashSet r5 = new HashSet();
        int i = 0;
    L3:
        int r6 = r10.A01;
        if (A03[4].charAt(23) == 'I') goto L41;
        String[] r2 = A03;
        r2[2] = "meGLfV23Rzl9igGpAxJQFKheW1LS";
        r2[5] = "FiWVyQMXAFPncybwnc3GZ7";
        if (i >= r6) goto L22;
        Format r0 = r10.A01(i);
        int r3 = r0.A05;
        int r1 = r0.A0C;
        if (r12 == false) goto L20;
        String r7 = null;
    L10:
        GW r8 = new GW(r3, r1, r7);
        if (r5.add(r8) == false) goto L16;
        int configurationCount = A04(r10, r11, r8);
        if (A03[1].charAt(28) == 'F') goto L17;
        if (configurationCount <= r4) goto L16;
    L15:
        r9 = r8;
        r4 = configurationCount;
        goto L16
    L17:
        A03[1] = "qbEeyg8BdzMApnixm7aM3K2w4BJzFZ2Y";
        if (configurationCount > r4) goto L15;
    L16:
        i = i + 1;
        goto L3
    L20:
        r7 = r0.A0O;
        goto L10
    L22:
        if (r4 <= 1) goto L39;
        int[] r13 = new int[r4];
        int r14 = 0;
        if (A03[4].charAt(23) == 'I') goto L36;
        String[] r15 = A03;
        r15[2] = "4LRww03tsnXN2lDzEbKe5Z8dH5qv";
        r15[5] = "mlJWR4ilrpKl1KfE3NcYmb";
        int r16 = 0;
    L26:
        int selectedConfigurationTrackCount = r10.A01;
        if (r16 >= selectedConfigurationTrackCount) goto L37;
        Format r17 = r10.A01(r16);
        int configurationCount2 = r11[r16];
        Object r18 = AbstractC3336Ha.A01(r9);
        if (A03[1].charAt(28) != 'F') goto L31;
        A03[4] = "nSxM8ZPkvfs0IWAG7eseSPBOLfK4wpcw";
        if (A0J(r17, configurationCount2, (GW) r18) == false) goto L35;
        int selectedConfigurationTrackCount2 = r14 + 1;
        r13[r14] = r16;
        r14 = selectedConfigurationTrackCount2;
    L35:
        r16 = r16 + 1;
        goto L26
    L31:
        throw new RuntimeException();
    L37:
        return r13;
    L36:
        r16 = 0;
        goto L26
    L39:
        return A04;
    L41:
        throw new RuntimeException();
    }

    public static int[] A0O(TrackGroup r15, int[] r16, boolean r17, int i, int r19, int selectedMimeTypeTrackCount, int r21, int r22, int r23, boolean r24) {
        if (r15.A01 < 2) goto L5;
        List<Integer> r11 = A0D(r15, r22, r23, r24);
        if (r11.size() < 2) goto L9;
        String selectedMimeType = null;
        if (r17 == true) goto L21;
        HashSet r3 = new HashSet();
        int r2 = 0;
        int selectedMimeTypeTrackCount2 = 0;
    L14:
        if (selectedMimeTypeTrackCount2 >= r11.size()) goto L21;
        String r7 = r15.A01(r11.get(selectedMimeTypeTrackCount2).intValue()).A0O;
        if (r3.add(r7) == false) goto L20;
        int countForMimeType = A03(r15, r16, i, r7, r19, selectedMimeTypeTrackCount, r21, r11);
        if (countForMimeType <= r2) goto L20;
        selectedMimeType = r7;
        r2 = countForMimeType;
    L20:
        selectedMimeTypeTrackCount2 = selectedMimeTypeTrackCount2 + 1;
    L21:
        A0F(r15, r16, i, selectedMimeType, r19, selectedMimeTypeTrackCount, r21, r11);
        if (r11.size() >= 2) goto L30;
        return A04;
    L30:
        return IF.A0j(r11);
    L9:
        return A04;
    L5:
        return A04;
    }

    private final InterfaceC3317Gg[] A0P(C3315Ge r19, int[][][] r20, int[] r21, DefaultTrackSelector$Parameters r22) throws C31519c {
        int r3 = r19.A00();
        InterfaceC3317Gg[] r2 = new InterfaceC3317Gg[r3];
        boolean seenVideoRendererWithMappedTracks = false;
        boolean r8 = false;
        int r1 = 0;
    L4:
        if (r1 >= r3) goto L18;
        if (2 != r19.A01(r1)) goto L15;
        if (r8 == true) goto L12;
        r2[r1] = A0B(r19.A02(r1), r20[r1], r21[r1], r22, this.A00);
        if (r2[r1] == null) goto L17;
        r8 = true;
        goto L12
    L17:
        r8 = false;
    L12:
        if (r19.A02(r1).A01 <= 0) goto L16;
        boolean r0 = true;
    L14:
        seenVideoRendererWithMappedTracks = seenVideoRendererWithMappedTracks | r0;
        goto L15
    L16:
        r0 = false;
    L15:
        r1 = r1 + 1;
        goto L4
    L18:
        boolean r10 = false;
        int rendererCount = 0;
        int r9 = 0;
    L19:
        if (r9 >= r3) goto L43;
        int r7 = r19.A01(r9);
        switch(r7) {
            case 1: goto L34;
            case 2: goto L23;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        r2[r9] = A06(r7, r19.A02(r9), r20[r9], r22);
        goto L23
    L24:
        if (rendererCount != 0) goto L23;
        r2[r9] = A08(r19.A02(r9), r20[r9], r22);
        if (r2[r9] == null) goto L32;
        rendererCount = 1;
    L29:
        if (A03[1].charAt(28) != 'F') goto L31;
        String[] r11 = A03;
        r11[2] = "QJl7DztNVPNycYqDWlGKy9194VAG";
        r11[5] = "9kW2zRUIc2UhcVCPTVcu4Y";
        goto L23
    L31:
        throw new RuntimeException();
    L32:
        rendererCount = 0;
        goto L29
    L34:
        if (r10 == true) goto L23;
        TrackGroupArray r13 = r19.A02(r9);
        int[][] r14 = r20[r9];
        int i = r21[r9];
        if (seenVideoRendererWithMappedTracks == false) goto L41;
        InterfaceC3316Gf r4 = null;
    L38:
        r2[r9] = A0A(r13, r14, i, r22, r4);
        if (r2[r9] == null) goto L42;
        r10 = true;
        goto L23
    L42:
        r10 = false;
        goto L23
    L41:
        r4 = this.A00;
    L23:
        r9 = r9 + 1;
        goto L19
    L43:
        return r2;
    }

    @Override // com.facebook.ads.redexgen.X.W6
    public final Pair<AB[], InterfaceC3317Gg[]> A0V(C3315Ge r11, int[][][] r12, int[] r13) throws C31519c {
        DefaultTrackSelector$Parameters r6 = this.A01.get();
        int r5 = r11.A00();
        InterfaceC3317Gg[] r4 = A0P(r11, r12, r13, r6);
        int i = 0;
    L4:
        if (i >= r5) goto L18;
        if (r6.A06(i) == false) goto L9;
        r4[i] = null;
    L8:
        i = i + 1;
        goto L4
    L9:
        TrackGroupArray r1 = r11.A02(i);
        if (r6.A07(i, r1) == false) goto L8;
        DefaultTrackSelector$SelectionOverride r7 = r6.A05(i, r1);
        if (r7 != null) goto L15;
        r4[i] = null;
        goto L8
    L15:
        if (r7.A01 != 1) goto L17;
        TrackGroup r2 = r1.A01(r7.A00);
        int rendererCount = r7.A02[0];
        r4[i] = new C3213Bn(r2, rendererCount);
        goto L8
    L17:
        r4[i] = ((InterfaceC3316Gf) AbstractC3336Ha.A01(this.A00)).A4o(r1.A01(r7.A00), r7.A02);
        goto L8
    L18:
        AB[] rendererConfigurations = new AB[r5];
        int r3 = 0;
    L19:
        if (r3 >= r5) goto L32;
        if (r6.A06(r3) == true) goto L31;
        int rendererCount2 = r11.A01(r3);
        if (rendererCount2 != 5) goto L25;
    L26:
        boolean r0 = true;
    L27:
        if (r0 == false) goto L30;
        AB r8 = AB.A01;
    L29:
        rendererConfigurations[r3] = r8;
        r3 = r3 + 1;
        goto L19
    L30:
        r8 = null;
        goto L29
    L25:
        if (r4[r3] != null) goto L26;
    L31:
        r0 = false;
        goto L27
    L32:
        A0G(r11, r12, rendererConfigurations, r4, r6.A04);
        return Pair.create(rendererConfigurations, r4);
    }
}
