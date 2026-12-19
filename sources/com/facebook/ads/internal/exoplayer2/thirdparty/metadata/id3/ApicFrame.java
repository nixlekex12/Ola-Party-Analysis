package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3246Dc;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ApicFrame extends Id3Frame {
    public static byte[] A04;
    public static final Parcelable.Creator<ApicFrame> CREATOR = null;
    public final int A00;
    public final String A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 63);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{-90, -102, -34, -33, -19, -35, -20, -29, -22, -18, -29, -23, -24, -73, -122, 108, -71, -75, -71, -79, -96, -59, -68, -79, -119, -110, -95, -102, -108};
    }

    static {
        A01();
        CREATOR = new C3246Dc();
    }

    public ApicFrame(Parcel r4) {
        super(A00(25, 4, 18));
        this.A02 = r4.readString();
        this.A01 = r4.readString();
        this.A00 = r4.readInt();
        this.A03 = r4.createByteArray();
    }

    public ApicFrame(String r4, String r5, int r6, byte[] r7) {
        super(A00(25, 4, 18));
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A03 = r7;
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
        ApicFrame r6 = (ApicFrame) r5;
        if (this.A00 == r6.A00) goto L13;
    L19:
        return false;
    L13:
        if (IF.A0g(this.A02, r6.A02) == false) goto L19;
        if (IF.A0g(this.A01, r6.A01) == false) goto L19;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int result = this.A00;
        int result2 = ((17 * 31) + result) * 31;
        String r0 = this.A02;
        int r2 = 0;
        if (r0 == null) goto L10;
        int result3 = r0.hashCode();
    L5:
        int result4 = (result2 + result3) * 31;
        String r1 = this.A01;
        if (r1 == null) goto L9;
        r2 = r1.hashCode();
    L9:
        return ((result4 + r2) * 31) + Arrays.hashCode(this.A03);
    L10:
        result3 = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(14, 11, 13) + this.A02 + A00(0, 14, 59) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A02);
        r2.writeString(this.A01);
        r2.writeInt(this.A00);
        r2.writeByteArray(this.A03);
    }
}
