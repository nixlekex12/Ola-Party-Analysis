package com.facebook.ads.internal.exoplayer2.thirdparty.video;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.IF;
import com.facebook.ads.redexgen.X.II;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ColorInfo implements Parcelable {
    public static byte[] A05;
    public static String[] A06;
    public static final Parcelable.Creator<ColorInfo> CREATOR = null;
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final byte[] A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{30, 39, 43, 74, 102, 101, 102, 123, 64, 103, 111, 102, 33};
    }

    static {
        A06 = new String[]{"80VQOWtIFrOobbxiMsxZdJTT", "F010wdynq8oj1", "1G8DV5AZ5I95f1Je9i", "ymE5EqK7GRiHyv0bpa0nYI", "4rOqPYPNlmCZeQv62KaGY4PxmKKPRa2g", "BPp15N33wFN89GcqQAl924yYn9nOt5sV", "FKpG2ntl7oOqvW7BdDSBpi7R", "DKlX5mgkT3I8HdnXnsQ2T61BH17ERsuH"};
        A01();
        CREATOR = new II();
    }

    public ColorInfo(int r1, int r2, int r3, byte[] r4) {
        this.A02 = r1;
        this.A01 = r2;
        this.A03 = r3;
        this.A04 = r4;
    }

    public ColorInfo(Parcel r2) {
        this.A02 = r2.readInt();
        this.A01 = r2.readInt();
        this.A03 = r2.readInt();
        boolean hasHdrStaticInfo = IF.A0f(r2);
        if (hasHdrStaticInfo == false) goto L7;
        byte[] r0 = r2.createByteArray();
    L5:
        this.A04 = r0;
        return;
    L7:
        r0 = null;
        goto L5
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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
        ColorInfo r7 = (ColorInfo) r6;
        if (this.A02 == r7.A02) goto L13;
    L20:
        return false;
    L13:
        if (this.A01 != r7.A01) goto L20;
        if (this.A03 != r7.A03) goto L20;
        boolean r3 = Arrays.equals(this.A04, r7.A04);
        String[] r2 = A06;
        String r1 = r2[0];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L19;
        String[] r4 = A06;
        r4[7] = "F1LHbAULyMenVjTtnzL0DsTHigunRdPq";
        r4[4] = "k1FYGNTHyHoYlkM0jxfoMEweUKnWRrXG";
        if (r3 == false) goto L20;
        return true;
    L19:
        throw new RuntimeException();
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L5;
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A01) * 31;
        int result3 = this.A03;
        this.A00 = ((result2 + result3) * 31) + Arrays.hashCode(this.A04);
    L5:
        int result4 = this.A00;
        return result4;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(A00(3, 10, 53)).append(this.A02);
        String r2 = A00(1, 2, 55);
        StringBuilder r1 = r3.append(r2).append(this.A01).append(r2).append(this.A03).append(r2);
        if (this.A04 == null) goto L7;
        boolean r0 = true;
    L6:
        return r1.append(r0).append(A00(0, 1, 11)).toString();
    L7:
        r0 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.A02);
        r2.writeInt(this.A01);
        r2.writeInt(this.A03);
        if (this.A04 == null) goto L9;
        boolean r0 = true;
    L5:
        IF.A0V(r2, r0);
        byte[] r1 = this.A04;
        if (r1 == null) goto L10;
        r2.writeByteArray(r1);
        return;
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }
}
