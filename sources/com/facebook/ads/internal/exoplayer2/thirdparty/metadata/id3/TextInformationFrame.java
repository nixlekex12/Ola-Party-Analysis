package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3252Dm;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TextInformationFrame extends Id3Frame {
    public static byte[] A02;
    public static String[] A03;
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = null;
    public final String A00;
    public final String A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 109);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{6, 28, 74, 93, 80, 73, 89, 1};
    }

    static {
        A03 = new String[]{"UHiWQkFfOP", "HaYaoJ92KMKNMlK5UxT2lxTBpVXkrTkt", "0y7H8d3o2K", "NCEzepVrk44eZcfll4dhPsyW7k9Q", "0", "8ivycKNC9UkpYGv", "31yIvEesXu", "8uXL860ipDF8qUSZKyPgrhTiCr3qczlP"};
        A01();
        CREATOR = new C3252Dm();
    }

    public TextInformationFrame(Parcel r2) {
        super(r2.readString());
        this.A00 = r2.readString();
        this.A01 = r2.readString();
    }

    public TextInformationFrame(String r1, String r2, String r3) {
        super(r1);
        this.A00 = r2;
        this.A01 = r3;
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
        TextInformationFrame r7 = (TextInformationFrame) r6;
        boolean r3 = this.A00.equals(r7.A00);
        String[] r2 = A03;
        String r1 = r2[2];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L13;
        A03[4] = "bC2";
        if (r3 == true) goto L17;
    L21:
        return false;
    L17:
        if (IF.A0g(this.A00, r7.A00) == false) goto L21;
        if (IF.A0g(this.A01, r7.A01) == false) goto L21;
        return true;
    L13:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int result2 = ((17 * 31) + result) * 31;
        String r0 = this.A00;
        int r4 = 0;
        if (r0 == null) goto L12;
        int r1 = r0.hashCode();
    L5:
        int r3 = (result2 + r1) * 31;
        if (A03[4].length() == 14) goto L14;
        String[] r2 = A03;
        r2[2] = "lCUsvvXmhk";
        r2[6] = "KftcCyu3Cg";
        String r5 = this.A01;
        if (r5 == null) goto L11;
        r4 = r5.hashCode();
    L11:
        return r3 + r4;
    L14:
        throw new RuntimeException();
    L12:
        r1 = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 8, 81) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeString(this.A00);
        r2.writeString(this.A01);
    }
}
