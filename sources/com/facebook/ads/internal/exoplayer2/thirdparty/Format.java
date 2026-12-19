package com.facebook.ads.internal.exoplayer2.thirdparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;
import com.facebook.ads.redexgen.X.C31629n;
import com.facebook.ads.redexgen.X.IF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Format implements Parcelable {
    public static byte[] A0R;
    public static String[] A0S;
    public static final Parcelable.Creator<Format> CREATOR = null;
    public int A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final long A0G;
    public final DrmInitData A0H;
    public final Metadata A0I;
    public final ColorInfo A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final List<byte[]> A0P;
    public final byte[] A0Q;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 42 out of bounds for length 35
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public Format(String r8, String r9, String r10, String r11, int r12, int r13, int r14, int r15, float r16, int r17, float r18, byte[] r19, int r20, ColorInfo r21, int r22, int r23, int r24, int r25, int r26, int r27, String r28, int r29, long r30, List<byte[]> r32, DrmInitData r33, Metadata r34) {
        int r6 = r17;
        float r5 = r18;
        List<byte[]> r0 = r32;
        int r3 = r26;
        int r4 = r25;
        this.A0M = r8;
        this.A0L = r9;
        this.A0O = r10;
        this.A0K = r11;
        this.A04 = r12;
        this.A09 = r13;
        this.A0F = r14;
        this.A08 = r15;
        this.A01 = r16;
        if (r6 != (-1)) goto L5;
        r6 = 0;
    L5:
        this.A0B = r6;
        if (r5 != (-1.0f)) goto L8;
        r5 = 1.0f;
    L8:
        this.A02 = r5;
        this.A0Q = r19;
        this.A0E = r20;
        this.A0J = r21;
        this.A05 = r22;
        this.A0C = r23;
        this.A0A = r24;
        if (r4 != (-1)) goto L11;
        r4 = 0;
    L11:
        this.A06 = r4;
        if (r3 != (-1)) goto L14;
        r3 = 0;
    L14:
        this.A07 = r3;
        this.A0D = r27;
        this.A0N = r28;
        this.A03 = r29;
        this.A0G = r30;
        if (r0 != null) goto L17;
        r0 = Collections.emptyList();
    L17:
        this.A0P = r0;
        this.A0H = r33;
        this.A0I = r34;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A07(String r8, String r9, String r10, int r11, int r12, int r13, int r14, List<byte[]> r15, DrmInitData r16, int r17, String r18) {
        return A06(r8, r9, r10, r11, r12, r13, r14, -1, r15, r16, r17, r18);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 39 out of bounds for length 39
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A09(String r28, String r29, String r30, int r31, int r32, String r33, int r34, DrmInitData r35, long r36, List<byte[]> r38) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, r33, r34, r36, r38, r35, null);
    }

    public static String A0C(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0R, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 47);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0R = new byte[]{-64, -76, -91, -103, -44, -70, -29, -26, -31, -43, -24, -100, -4, -56, 7, -42, -54, 5};
    }

    static {
        A0S = new String[]{"GkCJdc4gcEDyhSrmAvmdIhMcpgWdcGAD", "P7wJti8h4DQilFv1", "JfTD4DJXTv4PkONbD5mKaVW4fPbL8TvR", "vxuFoFca8hdNpr1LxNr2zKx53RimwM0h", "bhZpzqqZQOeAHwzqKdvv0PgUhXvz16sV", "CbjUY4sgiKfKafV0T546ZMOdyjpyhZSd", "yWUjvB0PPIH7", "Rw2LdMGLtrNyL7BxoibJQnsrtGr9rdxr"};
        A0D();
        CREATOR = new C31629n();
    }

    public Format(Parcel r5) {
        this.A0M = r5.readString();
        this.A0L = r5.readString();
        this.A0O = r5.readString();
        this.A0K = r5.readString();
        this.A04 = r5.readInt();
        this.A09 = r5.readInt();
        this.A0F = r5.readInt();
        this.A08 = r5.readInt();
        this.A01 = r5.readFloat();
        this.A0B = r5.readInt();
        this.A02 = r5.readFloat();
        boolean hasProjectionData = IF.A0f(r5);
        if (hasProjectionData == false) goto L8;
        byte[] r0 = r5.createByteArray();
    L5:
        this.A0Q = r0;
        this.A0E = r5.readInt();
        this.A0J = (ColorInfo) r5.readParcelable(ColorInfo.class.getClassLoader());
        this.A05 = r5.readInt();
        this.A0C = r5.readInt();
        this.A0A = r5.readInt();
        this.A06 = r5.readInt();
        this.A07 = r5.readInt();
        this.A0D = r5.readInt();
        this.A0N = r5.readString();
        this.A03 = r5.readInt();
        this.A0G = r5.readLong();
        int r3 = r5.readInt();
        this.A0P = new ArrayList(r3);
        int i = 0;
    L6:
        if (i >= r3) goto L9;
        this.A0P.add(r5.createByteArray());
        i = i + 1;
        goto L6
    L9:
        this.A0H = (DrmInitData) r5.readParcelable(DrmInitData.class.getClassLoader());
        this.A0I = (Metadata) r5.readParcelable(Metadata.class.getClassLoader());
        return;
    L8:
        r0 = null;
        goto L5
    }

    public static Format A00(String r1, String r2, int r3, String r4) {
        return A01(r1, r2, r3, r4, null);
    }

    public static Format A01(String r11, String r12, int r13, String r14, DrmInitData r15) {
        return A09(r11, r12, null, -1, r13, r14, -1, r15, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format A02(String r28, String r29, long r30) {
        return new Format(r28, null, r29, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, r30, null, null, null);
    }

    public static Format A03(String r14, String r15, String r16, int r17, int r18, int r19, int r20, float r21, List<byte[]> r22, int r23, float r24, DrmInitData r25) {
        return A04(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, null, -1, null, r25);
    }

    public static Format A04(String r28, String r29, String r30, int r31, int r32, int r33, int r34, float r35, List<byte[]> r36, int r37, float r38, byte[] r39, int r40, ColorInfo r41, DrmInitData r42) {
        return new Format(r28, null, r29, r30, r31, r32, r33, r34, r35, r37, r38, r39, r40, r41, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, r36, r42, null);
    }

    public static Format A05(String r28, String r29, String r30, int r31, int r32, int r33, int r34, int r35, int r36, int r37, List<byte[]> r38, DrmInitData r39, int r40, String r41, Metadata r42) {
        return new Format(r28, null, r29, r30, r31, r32, -1, -1, -1.0f, -1, -1.0f, null, -1, null, r33, r34, r35, r36, r37, r40, r41, -1, Long.MAX_VALUE, r38, r39, r42);
    }

    public static Format A06(String r15, String r16, String r17, int r18, int r19, int r20, int r21, int r22, List<byte[]> initializationData, DrmInitData r24, int r25, String r26) {
        return A05(r15, r16, r17, r18, r19, r20, r21, r22, -1, -1, initializationData, r24, r25, r26, null);
    }

    public static Format A08(String r11, String r12, String r13, int r14, int r15, String r16, int r17, DrmInitData r18) {
        return A09(r11, r12, r13, r14, r15, r16, r17, r18, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format A0A(String r28, String r29, String r30, int r31, int r32, List<byte[]> r33, String r34, DrmInitData r35) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, r34, -1, Long.MAX_VALUE, r33, r35, null);
    }

    public static Format A0B(String r28, String r29, String r30, int r31, DrmInitData r32) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, r32, null);
    }

    public final int A0E() {
        int r2 = this.A0F;
        if (r2 == (-1)) goto L6;
        int r0 = this.A08;
        if (r0 != (-1)) goto L9;
        return -1;
    L9:
        return r2 * r0;
    L6:
        return -1;
    }

    public final Format A0F(int r46) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, r46, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0G(int r48, int r49) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, r48, r49, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0H(long r48) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, r48, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0I(DrmInitData r47) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, r47, this.A0I);
    }

    public final Format A0J(Metadata r47) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, r47);
    }

    public final boolean A0K(Format r7) {
        if (this.A0P.size() == r7.A0P.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        List<byte[]> r4 = this.A0P;
        if (A0S[3].charAt(4) == '0') goto L17;
        A0S[2] = "uHGTVrJUseEQDWcSJLRyHn1PY5AFGLRu";
        int i = r4.size();
        if (r3 >= i) goto L14;
        if (Arrays.equals(this.A0P.get(r3), r7.A0P.get(r3)) == false) goto L12;
        r3 = r3 + 1;
        goto L6
    L12:
        return false;
    L14:
        return true;
    L17:
        throw new RuntimeException();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        Format r8 = (Format) r7;
        if (this.A04 == r8.A04) goto L13;
    L32:
        return false;
    L13:
        if (this.A09 != r8.A09) goto L32;
        int r3 = this.A0F;
        if (A0S[4].charAt(8) == '9') goto L31;
        A0S[3] = "YrEQPEqu2GB6vlsdXjmJSeOGWAWP5tGQ";
        if (r3 != r8.A0F) goto L32;
        if (this.A08 != r8.A08) goto L32;
        if (this.A01 != r8.A01) goto L32;
        if (this.A0B != r8.A0B) goto L32;
        if (this.A02 != r8.A02) goto L32;
        if (this.A0E != r8.A0E) goto L32;
        int r4 = this.A05;
        if (A0S[2].charAt(6) != 'J') goto L31;
        A0S[5] = "dtmGMsl47Kb3ocf3vaQ48H6EwFmy0d0E";
        if (r4 != r8.A05) goto L32;
        if (this.A0C != r8.A0C) goto L32;
        if (this.A0A != r8.A0A) goto L32;
        if (this.A06 != r8.A06) goto L32;
        if (this.A07 != r8.A07) goto L32;
        if (this.A0G != r8.A0G) goto L32;
        if (this.A0D != r8.A0D) goto L32;
        String r5 = this.A0M;
        String[] r2 = A0S;
        String r1 = r2[0];
        String r6 = r2[7];
        if (r1.charAt(28) == r6.charAt(28)) goto L79;
        A0S[6] = "6Jv3P6Xd4u6L";
        if (IF.A0g(r5, r8.A0M) == false) goto L32;
    L52:
        if (IF.A0g(this.A0N, r8.A0N) == false) goto L32;
        if (this.A03 != r8.A03) goto L32;
        String r9 = this.A0L;
        if (A0S[6].length() == 12) goto L76;
        String[] r10 = A0S;
        r10[0] = "f4qynKSZGBMQmFS8yoPbqVTy60hYeCHe";
        r10[7] = "pyecG5gqeuRBtn7wAU0OCN03CmXuXhcb";
        if (IF.A0g(r9, r8.A0L) == false) goto L32;
    L60:
        if (IF.A0g(this.A0O, r8.A0O) == false) goto L32;
        if (IF.A0g(this.A0K, r8.A0K) == false) goto L32;
        if (IF.A0g(this.A0H, r8.A0H) == false) goto L32;
        if (IF.A0g(this.A0I, r8.A0I) == false) goto L32;
        ColorInfo r11 = this.A0J;
        String[] r12 = A0S;
        String r13 = r12[0];
        String r14 = r12[7];
        if (r13.charAt(28) == r14.charAt(28)) goto L31;
        A0S[4] = "rye8QllKI3Tp3xq4xqdTraq6YPVl5KkX";
        if (IF.A0g(r11, r8.A0J) == false) goto L32;
        if (Arrays.equals(this.A0Q, r8.A0Q) == false) goto L32;
        if (A0K(r8) == false) goto L32;
        return true;
    L76:
        A0S[2] = "P2mIdYJpvo0SLqii3TvA33Xjwdry7qiI";
        if (IF.A0g(r9, r8.A0L) == false) goto L32;
    L79:
        A0S[1] = "9bj8jGrex8FoihHu";
        if (IF.A0g(r5, r8.A0M) == false) goto L32;
    L31:
        throw new RuntimeException();
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L26;
        int r1 = 17 * 31;
        String r0 = this.A0M;
        int r2 = 0;
        if (r0 != null) goto L33;
        int result = 0;
    L7:
        int result2 = (r1 + result) * 31;
        String r3 = this.A0L;
        if (r3 != null) goto L32;
        int r4 = 0;
    L10:
        int result3 = (result2 + r4) * 31;
        String r5 = this.A0O;
        if (r5 != null) goto L31;
        int result4 = 0;
    L13:
        int result5 = (result3 + result4) * 31;
        String r6 = this.A0K;
        if (r6 != null) goto L30;
        int r7 = 0;
    L16:
        int result6 = (result5 + r7) * 31;
        int result7 = this.A04;
        int result8 = (((result6 + result7) * 31) + this.A0F) * 31;
        int result9 = this.A08;
        int result10 = (((result8 + result9) * 31) + this.A05) * 31;
        int result11 = this.A0C;
        int result12 = (result10 + result11) * 31;
        String r8 = this.A0N;
        if (r8 != null) goto L29;
        int r9 = 0;
    L19:
        int result13 = (result12 + r9) * 31;
        int result14 = this.A03;
        int result15 = (result13 + result14) * 31;
        DrmInitData r10 = this.A0H;
        if (r10 != null) goto L28;
        int r11 = 0;
    L22:
        int result16 = (result15 + r11) * 31;
        Metadata r12 = this.A0I;
        if (r12 != null) goto L27;
    L24:
        this.A00 = result16 + r2;
        goto L26
    L27:
        r2 = r12.hashCode();
        goto L24
    L28:
        r11 = r10.hashCode();
        goto L22
    L29:
        r9 = r8.hashCode();
        goto L19
    L30:
        r7 = r6.hashCode();
        goto L16
    L31:
        result4 = r5.hashCode();
        goto L13
    L32:
        r4 = r3.hashCode();
        goto L10
    L33:
        result = r0.hashCode();
    L26:
        return this.A00;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(A0C(5, 7, 69)).append(this.A0M);
        String r4 = A0C(0, 2, 101);
        return r3.append(r4).append(this.A0L).append(r4).append(this.A0O).append(r4).append(this.A04).append(r4).append(this.A0N).append(A0C(2, 3, 74)).append(this.A0F).append(r4).append(this.A08).append(r4).append(this.A01).append(A0C(14, 4, 123)).append(this.A05).append(r4).append(this.A0C).append(A0C(12, 2, 112)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.A0M);
        r5.writeString(this.A0L);
        r5.writeString(this.A0O);
        r5.writeString(this.A0K);
        r5.writeInt(this.A04);
        r5.writeInt(this.A09);
        r5.writeInt(this.A0F);
        r5.writeInt(this.A08);
        r5.writeFloat(this.A01);
        r5.writeInt(this.A0B);
        r5.writeFloat(this.A02);
        if (this.A0Q == null) goto L11;
        boolean r0 = true;
    L5:
        IF.A0V(r5, r0);
        byte[] r1 = this.A0Q;
        if (r1 == null) goto L8;
        r5.writeByteArray(r1);
    L8:
        r5.writeInt(this.A0E);
        r5.writeParcelable(this.A0J, r6);
        r5.writeInt(this.A05);
        r5.writeInt(this.A0C);
        r5.writeInt(this.A0A);
        r5.writeInt(this.A06);
        r5.writeInt(this.A07);
        r5.writeInt(this.A0D);
        r5.writeString(this.A0N);
        r5.writeInt(this.A03);
        r5.writeLong(this.A0G);
        int i = this.A0P.size();
        r5.writeInt(i);
        int r2 = 0;
    L9:
        if (r2 >= i) goto L12;
        r5.writeByteArray(this.A0P.get(r2));
        r2 = r2 + 1;
        goto L9
    L12:
        r5.writeParcelable(this.A0H, 0);
        r5.writeParcelable(this.A0I, 0);
        return;
    L11:
        r0 = false;
        goto L5
    }
}
