package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3249Df;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static byte[] A05;
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = null;
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final String[] A03;
    public final Id3Frame[] A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{-99, -82, -87, -99};
    }

    static {
        A01();
        CREATOR = new C3249Df();
    }

    public ChapterTocFrame(Parcel r5) {
        super(A00(0, 4, 36));
        this.A00 = r5.readString();
        boolean r1 = false;
        if (r5.readByte() == 0) goto L11;
        boolean r0 = true;
    L5:
        this.A02 = r0;
        if (r5.readByte() == 0) goto L8;
        r1 = true;
    L8:
        this.A01 = r1;
        this.A03 = r5.createStringArray();
        int r3 = r5.readInt();
        this.A04 = new Id3Frame[r3];
        int r2 = 0;
    L9:
        if (r2 >= r3) goto L12;
        this.A04[r2] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r2 = r2 + 1;
        goto L9
    L12:
        return;
    L11:
        r0 = false;
        goto L5
    }

    public ChapterTocFrame(String r4, boolean r5, boolean r6, String[] r7, Id3Frame[] r8) {
        super(A00(0, 4, 36));
        this.A00 = r4;
        this.A02 = r5;
        this.A01 = r6;
        this.A03 = r7;
        this.A04 = r8;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        ChapterTocFrame r6 = (ChapterTocFrame) r5;
        if (this.A02 == r6.A02) goto L13;
    L21:
        return false;
    L13:
        if (this.A01 != r6.A01) goto L21;
        if (IF.A0g(this.A00, r6.A00) == false) goto L21;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L21;
        if (Arrays.equals(this.A04, r6.A04) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int r1 = ((((17 * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A01 ? 1 : 0)) * 31;
        String r0 = this.A00;
        if (r0 == null) goto L7;
        int r2 = r0.hashCode();
    L6:
        return r1 + r2;
    L7:
        r2 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeString(this.A00);
        r6.writeByte(this.A02 ? 1 : 0);
        r6.writeByte(this.A01 ? 1 : 0);
        r6.writeStringArray(this.A03);
        r6.writeInt(this.A04.length);
        Id3Frame[] r4 = this.A04;
        int r3 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r6.writeParcelable(r4[r1], 0);
        r1 = r1 + 1;
        goto L3
    }
}
