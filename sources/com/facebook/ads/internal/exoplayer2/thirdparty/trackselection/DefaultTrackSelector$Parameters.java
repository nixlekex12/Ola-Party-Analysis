package com.facebook.ads.internal.exoplayer2.thirdparty.trackselection;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.IF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DefaultTrackSelector$Parameters implements Parcelable {
    public static String[] A0I;
    public static final DefaultTrackSelector$Parameters A0J = null;
    public static final Parcelable.Creator<DefaultTrackSelector$Parameters> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> A0G;
    public final SparseBooleanArray A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A01(Parcel r6, SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r7) {
        int r5 = r7.size();
        r6.writeInt(r5);
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L9;
        int r2 = r7.keyAt(r4);
        Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride> r1 = r7.valueAt(r4);
        int r0 = r1.size();
        r6.writeInt(r2);
        r6.writeInt(r0);
        Iterator<Map.Entry<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r3 = r1.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<TrackGroupArray, DefaultTrackSelector$SelectionOverride> r8 = r3.next();
        r6.writeParcelable(r8.getKey(), 0);
        r6.writeParcelable(r8.getValue(), 0);
        goto L6
    L8:
        r4 = r4 + 1;
        goto L3
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A02(SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r5, SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r6) {
        int r4 = r5.size();
        if (r6.size() == r4) goto L5;
        return false;
    L5:
        int r2 = 0;
    L6:
        if (r2 >= r4) goto L13;
        int r0 = r6.indexOfKey(r5.keyAt(r2));
        if (r0 < 0) goto L11;
        if (A04(r5.valueAt(r2), r6.valueAt(r0)) == false) goto L11;
        r2 = r2 + 1;
    L11:
        return false;
    L13:
        return true;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A04(Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride> r5, Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride> r6) {
        int r1 = r5.size();
        if (r6.size() == r1) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r3 = r5.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        Map.Entry<TrackGroupArray, DefaultTrackSelector$SelectionOverride> r2 = r3.next();
        TrackGroupArray r4 = r2.getKey();
        if (r6.containsKey(r4) == false) goto L12;
        if (IF.A0g(r2.getValue(), r6.get(r4)) == true) goto L7;
    L12:
        return false;
    L13:
        return true;
    }

    static {
        A0I = new String[]{"xspOKqpsuNSHsU6yQ2hmF9xUBvSadBKT", "riC8v0KGC6T6xbiWSXBaQkex98EmMIIC", "9xWod89i1gOfKdrnPe3DKCHyV8RTz8jG", "XViGCx7W3TmophXTcjUeDQCnuDQ44POI", "w1EdEHwQfo8X2adbO9aKaB1kW84D", "Di1edpBPlwoBYmfejQX2YYRqdQKgNm", "Px6EOsH51hKuaKZF9Dy11SJny8y4mC2Q", "lJLgMmMCf61ooNf0l2gCJ"};
        A0J = new DefaultTrackSelector$Parameters();
        CREATOR = new GY();
    }

    public DefaultTrackSelector$Parameters() {
        this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
    }

    public DefaultTrackSelector$Parameters(Parcel r2) {
        this.A0G = A00(r2);
        this.A0H = r2.readSparseBooleanArray();
        this.A07 = r2.readString();
        this.A08 = r2.readString();
        this.A0E = IF.A0f(r2);
        this.A00 = r2.readInt();
        this.A0D = IF.A0f(r2);
        this.A09 = IF.A0f(r2);
        this.A0A = IF.A0f(r2);
        this.A03 = r2.readInt();
        this.A02 = r2.readInt();
        this.A01 = r2.readInt();
        this.A0C = IF.A0f(r2);
        this.A0B = IF.A0f(r2);
        this.A06 = r2.readInt();
        this.A05 = r2.readInt();
        this.A0F = IF.A0f(r2);
        this.A04 = r2.readInt();
    }

    public DefaultTrackSelector$Parameters(SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r3, SparseBooleanArray r4, String r5, String r6, boolean r7, int r8, boolean r9, boolean r10, boolean r11, int r12, int r13, int r14, boolean r15, boolean r16, int r17, int r18, boolean r19, int r20) {
        this.A0G = r3;
        this.A0H = r4;
        this.A07 = IF.A0L(r5);
        this.A08 = IF.A0L(r6);
        this.A0E = r7;
        this.A00 = r8;
        this.A0D = r9;
        this.A09 = r10;
        this.A0A = r11;
        this.A03 = r12;
        this.A02 = r13;
        this.A01 = r14;
        this.A0C = r15;
        this.A0B = r16;
        this.A06 = r17;
        this.A05 = r18;
        this.A0F = r19;
        this.A04 = r20;
    }

    public static SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> A00(Parcel r9) {
        int r8 = r9.readInt();
        SparseArray<Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride>> r7 = new SparseArray(r8);
        int r6 = 0;
    L3:
        if (r6 >= r8) goto L8;
        int r5 = r9.readInt();
        int overrideCount = r9.readInt();
        HashMap r3 = new HashMap(overrideCount);
        int i = 0;
    L5:
        if (i >= overrideCount) goto L7;
        r3.put((TrackGroupArray) r9.readParcelable(TrackGroupArray.class.getClassLoader()), (DefaultTrackSelector$SelectionOverride) r9.readParcelable(DefaultTrackSelector$SelectionOverride.class.getClassLoader()));
        i = i + 1;
        goto L5
    L7:
        r7.put(r5, r3);
        r6 = r6 + 1;
        goto L3
    L8:
        return r7;
    }

    public static boolean A03(SparseBooleanArray r7, SparseBooleanArray r8) {
        int r4 = r7.size();
        int firstSize = r8.size();
        if (firstSize == r4) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r4) goto L15;
        int firstSize2 = r7.keyAt(r3);
        int r5 = r8.indexOfKey(firstSize2);
        String[] r2 = A0I;
        String r1 = r2[1];
        String r6 = r2[3];
        int indexInFirst = r1.charAt(1);
        int firstSize3 = r6.charAt(1);
        if (indexInFirst == firstSize3) goto L14;
        String[] r9 = A0I;
        r9[4] = "TWCHslMtrSPWm8Xm1qbYb45ITo2f";
        r9[7] = "RLfCzsREQIu8GIT95ZyUn";
        if (r5 < 0) goto L11;
        r3 = r3 + 1;
        goto L6
    L11:
        return false;
    L14:
        throw new RuntimeException();
    L15:
        String[] r10 = A0I;
        String r11 = r10[1];
        String r12 = r10[3];
        int r13 = r11.charAt(1);
        int firstSize4 = r12.charAt(1);
        if (r13 == firstSize4) goto L19;
        String[] r14 = A0I;
        r14[1] = "9OmP0pM4oeSW4vYjuQnZsj7ARVAlNm9Q";
        r14[3] = "5jAxY38VzlYYY7G3iwLfCwgXJRn7HwV7";
        return true;
    L19:
        return true;
    }

    public final DefaultTrackSelector$SelectionOverride A05(int r2, TrackGroupArray r3) {
        Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride> overrides = this.A0G.get(r2);
        if (overrides != null) goto L5;
        return null;
    L5:
        return overrides.get(r3);
    }

    public final boolean A06(int r2) {
        return this.A0H.get(r2);
    }

    public final boolean A07(int r5, TrackGroupArray r6) {
        Map<TrackGroupArray, DefaultTrackSelector$SelectionOverride> overrides = this.A0G.get(r5);
        if (overrides == null) goto L10;
        boolean r3 = overrides.containsKey(r6);
        if (A0I[5].length() == 4) goto L12;
        A0I[0] = "lzejp6YakqFZkogBPOKTH5ufeqqszLCx";
        if (r3 == false) goto L10;
        return true;
    L12:
        throw new RuntimeException();
    L10:
        return false;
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
        DefaultTrackSelector$Parameters r8 = (DefaultTrackSelector$Parameters) r7;
        if (this.A0E == r8.A0E) goto L13;
    L51:
        return false;
    L13:
        if (this.A00 != r8.A00) goto L51;
        if (this.A0D != r8.A0D) goto L51;
        if (this.A09 != r8.A09) goto L51;
        if (this.A0A != r8.A0A) goto L51;
        if (this.A03 != r8.A03) goto L51;
        if (this.A02 != r8.A02) goto L51;
        if (this.A0C != r8.A0C) goto L51;
        if (this.A0B != r8.A0B) goto L51;
        boolean r4 = this.A0F;
        boolean r3 = r8.A0F;
        String[] r2 = A0I;
        String r1 = r2[1];
        String r5 = r2[3];
        if (r1.charAt(1) == r5.charAt(1)) goto L53;
        String[] r6 = A0I;
        r6[6] = "RsqquBPnZm6UmuAT62eIFIvrb8Rb5SvS";
        r6[2] = "EVCGEl3vM50CnHtU5PSWguXPf8LHPnJq";
        if (r4 != r3) goto L51;
        int r9 = this.A06;
        String[] r10 = A0I;
        String r11 = r10[4];
        String r0 = r10[7];
        if (r11.length() == r0.length()) goto L53;
        String[] r12 = A0I;
        r12[4] = "cpo4I3FMY0KaSh3J5gQMPV4i0iDz";
        r12[7] = "WmxBSRM06CbrVYU4lLmSD";
        if (r9 != r8.A06) goto L51;
        if (this.A05 != r8.A05) goto L51;
        if (this.A01 != r8.A01) goto L51;
        if (this.A04 != r8.A04) goto L51;
        if (TextUtils.equals(this.A07, r8.A07) == false) goto L51;
        if (TextUtils.equals(this.A08, r8.A08) == false) goto L51;
        if (A03(this.A0H, r8.A0H) == false) goto L51;
        if (A02(this.A0G, r8.A0G) == false) goto L51;
        return true;
    L53:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r2 = (((((((((((((((((((((((((((this.A0E ? 1 : 0) * 31) + this.A00) * 31) + (this.A0D ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + (this.A0A ? 1 : 0)) * 31) + this.A03) * 31) + this.A02) * 31) + (this.A0C ? 1 : 0)) * 31) + (this.A0B ? 1 : 0)) * 31) + (this.A0F ? 1 : 0)) * 31) + this.A06) * 31) + this.A05) * 31) + this.A01) * 31) + this.A04) * 31;
        String r0 = this.A07;
        int r1 = 0;
        if (r0 != null) goto L12;
        int r3 = 0;
    L5:
        int r4 = (r2 + r3) * 31;
        String r5 = this.A08;
        if (r5 != null) goto L11;
    L7:
        int r6 = r4 + r1;
        if (A0I[5].length() == 4) goto L14;
        String[] r7 = A0I;
        r7[6] = "0d6m0jAEOh63kopddSVpv8GRX8aDyFMT";
        r7[2] = "KnimCfQbzsddQD04DwcfcTRdj8ibyvkP";
        return r6;
    L14:
        throw new RuntimeException();
    L11:
        r1 = r5.hashCode();
        goto L7
    L12:
        r3 = r0.hashCode();
        goto L5
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        A01(r2, this.A0G);
        r2.writeSparseBooleanArray(this.A0H);
        r2.writeString(this.A07);
        r2.writeString(this.A08);
        IF.A0V(r2, this.A0E);
        r2.writeInt(this.A00);
        IF.A0V(r2, this.A0D);
        IF.A0V(r2, this.A09);
        IF.A0V(r2, this.A0A);
        r2.writeInt(this.A03);
        r2.writeInt(this.A02);
        r2.writeInt(this.A01);
        IF.A0V(r2, this.A0C);
        IF.A0V(r2, this.A0B);
        r2.writeInt(this.A06);
        r2.writeInt(this.A05);
        IF.A0V(r2, this.A0F);
        r2.writeInt(this.A04);
    }
}
