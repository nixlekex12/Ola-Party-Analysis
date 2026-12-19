package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3250Dg;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CommentFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<CommentFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {6, 10, 78, 79, 89, 73, 88, 67, 90, 94, 67, 69, 68, 23, 60, 38, 106, 103, 104, 97, 115, 103, 97, 99, 59, 58, 54, 52, 52};
        String[] r2 = A04;
        String r1 = r2[0];
        String r4 = r2[3];
        if (r1.charAt(13) == r4.charAt(13)) goto L7;
        A04[5] = "50zzeDfdVqwFNgLXNKNlO";
        A03 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"ZVxUvK3AVi8zNScJhnmsLSS8hdN9xGDP", "Sae5o8laqnaebHn0b5geSb", "di4VUyGUb0d2J3QUghf3nDKNpnAqdf", "nECZWQbQBeThiHkpci6eDFW5ke8cOEa4", "rLBxaDDsQGVx7mkozrVDErjzNKQrb0tz", "A0mDb7f35yqHYU5MpyZzu", "exPti4GjcfqcVzI7iQU1DQBToqhmep4Y", "Dp89LAvAt"};
        A01();
        CREATOR = new C3250Dg();
    }

    public CommentFrame(Parcel r4) {
        super(A00(25, 4, 68));
        this.A01 = r4.readString();
        this.A00 = r4.readString();
        this.A02 = r4.readString();
    }

    public CommentFrame(String r4, String r5, String r6) {
        super(A00(25, 4, 68));
        this.A01 = r4;
        this.A00 = r5;
        this.A02 = r6;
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
        CommentFrame r7 = (CommentFrame) r6;
        if (IF.A0g(this.A00, r7.A00) == true) goto L13;
    L18:
        return false;
    L13:
        if (IF.A0g(this.A01, r7.A01) == false) goto L18;
        boolean r3 = IF.A0g(this.A02, r7.A02);
        if (A04[2].length() != 30) goto L17;
        A04[4] = "6AjxNG6cPhdOIPoSxR67Sn9BDbBmgEKA";
        if (r3 == false) goto L18;
        return true;
    L17:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r1 = 17 * 31;
        String r0 = this.A01;
        int r2 = 0;
        if (r0 == null) goto L14;
        int result = r0.hashCode();
    L5:
        int result2 = (r1 + result) * 31;
        String r3 = this.A00;
        if (r3 == null) goto L13;
        int r4 = r3.hashCode();
    L8:
        int result3 = (result2 + r4) * 31;
        String r5 = this.A02;
        if (r5 == null) goto L12;
        r2 = r5.hashCode();
    L12:
        return result3 + r2;
    L13:
        r4 = 0;
        goto L8
    L14:
        result = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(14, 11, 59) + this.A01 + A00(0, 14, 23) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeString(this.A01);
        r2.writeString(this.A02);
    }
}
