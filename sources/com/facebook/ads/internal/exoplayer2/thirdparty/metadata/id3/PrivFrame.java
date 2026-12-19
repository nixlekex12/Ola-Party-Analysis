package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.Dl;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PrivFrame extends Id3Frame {
    public static byte[] A02;
    public static String[] A03;
    public static final Parcelable.Creator<PrivFrame> CREATOR = null;
    public final String A00;
    public final byte[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 89);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{85, 79, 0, 24, 1, 10, 29, 82, 125, 127, 100, 123};
    }

    static {
        A03 = new String[]{"s4wDOvnpFtTniUoQ4GhIqP8Ne4", "AJqwakPXQvqepdK1gNDDhD6mrVpAL34m", "V76vDeGZY92hJDaysHZ14ikGt7CVCjX9", "glGdDCuNCQUsQVDW6nyFPunlA03FXbmg", "wpXZS4D20GrCSOW5cyUhQPlOoPwJyqHP", "tGVPfAPgqp4j8DCD9KRMUL5D4hkSeyl5", "I5JIy50ZUYvTOxZYdqGUEDVGNI5Zaius", "ySAm23csf2WE3i3c6wljhI8SxF81jPn9"};
        A01();
        CREATOR = new Dl();
    }

    public PrivFrame(Parcel r4) {
        super(A00(8, 4, 116));
        this.A00 = r4.readString();
        this.A01 = r4.createByteArray();
    }

    public PrivFrame(String r4, byte[] r5) {
        super(A00(8, 4, 116));
        this.A00 = r4;
        this.A01 = r5;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (A03[4].charAt(14) == 'i') goto L23;
        A03[4] = "1okhidAP9wAc33vvVzVjP9G0LtIW3Syr";
        if (r6 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r6.getClass()) goto L11;
        if (A03[0].length() == 32) goto L21;
        A03[0] = "0j0m39eTEMk7iJyX9qSbKIFaQIBATa";
        PrivFrame r7 = (PrivFrame) r6;
        if (IF.A0g(this.A00, r7.A00) == true) goto L17;
    L19:
        return false;
    L17:
        if (Arrays.equals(this.A01, r7.A01) == false) goto L19;
        return true;
    L21:
        throw new RuntimeException();
    L23:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r1 = 17 * 31;
        String r0 = this.A00;
        if (r0 == null) goto L7;
        int result = r0.hashCode();
    L6:
        return ((r1 + result) * 31) + Arrays.hashCode(this.A01);
    L7:
        result = 0;
        goto L6
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 8, 54) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeByteArray(this.A01);
    }
}
