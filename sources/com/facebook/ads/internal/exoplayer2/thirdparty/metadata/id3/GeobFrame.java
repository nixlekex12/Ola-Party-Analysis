package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.Dh;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GeobFrame extends Id3Frame {
    public static byte[] A04;
    public static String[] A05;
    public static final Parcelable.Creator<GeobFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 81);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{-104, -116, -48, -47, -33, -49, -34, -43, -36, -32, -43, -37, -38, -87, -39, -51, 19, 22, 25, 18, 27, 14, 26, 18, -22, -107, 123, -56, -60, -56, -64, -81, -44, -53, -64, -104, 7, 5, 15, 2};
    }

    static {
        A05 = new String[]{"e4PaALyL2Y3QZZdSZfQ6CfJUdrEEqEQe", "RqR9wxO6hY3xmK69ggVcYnfUvCrzt81i", "9ysv0lhhv3sQtyjJmjeyyfrD9LW0jAjf", "qe7g0EhjvtprumUGxu9Q3hunkrllML", "cHAfqJiH2uoGuXkKEfHL", "oA1TxZHacOOH7vhqS4WqnB8Ay7IrUK", "lRQ7UCDPccJkM0SYbKNMrnYBvqFrtWw5", "K66Zv7tM6ZI"};
        A01();
        CREATOR = new Dh();
    }

    public GeobFrame(Parcel r4) {
        super(A00(36, 4, 111));
        this.A02 = r4.readString();
        this.A01 = r4.readString();
        this.A00 = r4.readString();
        this.A03 = r4.createByteArray();
    }

    public GeobFrame(String r4, String r5, String r6, byte[] r7) {
        super(A00(36, 4, 111));
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A03 = r7;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r6.getClass()) goto L9;
        GeobFrame r7 = (GeobFrame) r6;
        if (IF.A0g(this.A02, r7.A02) == true) goto L13;
    L21:
        return false;
    L13:
        if (IF.A0g(this.A01, r7.A01) == false) goto L21;
        String r3 = this.A00;
        if (A05[4].length() == 21) goto L23;
        A05[7] = "9rXxnJ3UHnS";
        if (IF.A0g(r3, r7.A00) == false) goto L21;
        if (Arrays.equals(this.A03, r7.A03) == false) goto L21;
        return true;
    L23:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r4 = 17 * 31;
        String r0 = this.A02;
        int r3 = 0;
        if (r0 == null) goto L9;
        int result = r0.hashCode();
    L5:
        int r5 = r4 + result;
        String[] r2 = A05;
        String r1 = r2[5];
        String r6 = r2[3];
        int r7 = r1.length();
        int result2 = r6.length();
        if (r7 != result2) goto L8;
        String[] r8 = A05;
        r8[1] = "KZ3f77MoQLAjhr2eDWVRLycu7lCXtr5S";
        r8[6] = "ROtPOyGTuIgMnCvtlr43BLYFfYj8taPq";
        int result3 = r5 * 31;
        String r9 = this.A01;
        if (r9 == null) goto L18;
        int result4 = r9.hashCode();
    L13:
        int result5 = (result3 + result4) * 31;
        String r10 = this.A00;
        if (r10 == null) goto L17;
        r3 = r10.hashCode();
    L17:
        return ((result5 + r3) * 31) + Arrays.hashCode(this.A03);
    L18:
        result4 = 0;
        goto L13
    L8:
        throw new RuntimeException();
    L9:
        result = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(25, 11, 10) + this.A02 + A00(14, 11, 92) + this.A01 + A00(0, 14, 27) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A02);
        r2.writeString(this.A01);
        r2.writeString(this.A00);
        r2.writeByteArray(this.A03);
    }
}
