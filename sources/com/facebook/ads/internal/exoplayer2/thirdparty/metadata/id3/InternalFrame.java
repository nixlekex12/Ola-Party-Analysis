package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AbstractC3336Ha;
import com.facebook.ads.redexgen.X.Dk;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class InternalFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<InternalFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 119);
        if (A04[4].length() != 19) goto L8;
        A04[1] = "ksucHZMTxUYPWlnKQAaWw2DlZRkSfW4N";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{24, 12, 80, 81, 95, 79, 94, 85, 92, 96, 85, 91, 90, 41, -10, -10, -10, -10, 21, -5, Utf8.REPLACEMENT_BYTE, 74, 72, 60, 68, 73, 24};
    }

    static {
        A04 = new String[]{"6rP4TJ9dhvMapE0BBZceDYfMTh4TojcA", "lrdqSGw0HHSMAmwwx11wdr3YvkS3wUYa", "52ASZuwC", "0jlxCR8O", "LXKWLHHeOrS5lOritYi", "jXqOduePiWSkMNmBBFDcJBYI5WgIxX01", "Y9tl", "Ni0nwvF"};
        A01();
        CREATOR = new Dk();
    }

    public InternalFrame(Parcel r4) {
        super(A00(14, 4, 82));
        this.A01 = (String) AbstractC3336Ha.A01(r4.readString());
        this.A00 = (String) AbstractC3336Ha.A01(r4.readString());
        this.A02 = (String) AbstractC3336Ha.A01(r4.readString());
    }

    public InternalFrame(String r4, String r5, String r6) {
        super(A00(14, 4, 82));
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
        InternalFrame r7 = (InternalFrame) r6;
        boolean r3 = IF.A0g(this.A00, r7.A00);
        if (A04[4].length() != 19) goto L13;
        A04[4] = "WYnJcvlfdgkhEaINowX";
        if (r3 == true) goto L17;
    L21:
        return false;
    L17:
        if (IF.A0g(this.A01, r7.A01) == false) goto L21;
        if (IF.A0g(this.A02, r7.A02) == false) goto L21;
        return true;
    L13:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r1 = 17 * 31;
        String r0 = this.A01;
        int r2 = 0;
        if (r0 == null) goto L16;
        int result = r0.hashCode();
    L5:
        int result2 = (r1 + result) * 31;
        String r3 = this.A00;
        if (r3 == null) goto L15;
        int result3 = r3.hashCode();
    L8:
        int r4 = (result2 + result3) * 31;
        String r5 = this.A02;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        int r6 = r4 + r2;
        if (A04[2].length() != 8) goto L14;
        A04[2] = "LCjFSYtL";
        return r6;
    L14:
        throw new RuntimeException();
    L15:
        result3 = 0;
        goto L8
    L16:
        result = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(18, 9, 100) + this.A01 + A00(0, 14, 117) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeString(this.A01);
        r2.writeString(this.A02);
    }
}
