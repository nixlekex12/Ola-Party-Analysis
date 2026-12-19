package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3248De;
import com.facebook.ads.redexgen.X.IF;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ChapterFrame extends Id3Frame {
    public static byte[] A06;
    public static String[] A07;
    public static final Parcelable.Creator<ChapterFrame> CREATOR = null;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final Id3Frame[] A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 103);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A06 = new byte[]{16, 21, 14, 29};
    }

    static {
        A07 = new String[]{"QpJSSLL1pAOhHOIuNBRkrzmXt1j3kGrp", "YDXCC3i5xiwq8rKE5Vv8RtOzkk3qmOGu", "a9Dyegh0cUh2NB45defTztP9U1vgFmVz", "Fo5phTLuHzrdJakbpxdIKAmZ2lieOpY4", "dsZIUxvA4XNulUgaba6Xxwm2YLZaneQj", "tf5IGK9pdoxQzr6GjeVrhLEpaxS6glNY", "h51Nv655qNU0F3QlRFxqTHMWff2CX7Q9", "n0uNxI60"};
        A01();
        CREATOR = new C3248De();
    }

    public ChapterFrame(Parcel r5) {
        super(A00(0, 4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        this.A04 = r5.readString();
        this.A01 = r5.readInt();
        this.A00 = r5.readInt();
        this.A03 = r5.readLong();
        this.A02 = r5.readLong();
        int r3 = r5.readInt();
        this.A05 = new Id3Frame[r3];
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L5;
        this.A05[r2] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r2 = r2 + 1;
        goto L3
    }

    public ChapterFrame(String r4, int r5, int r6, long r7, long r9, Id3Frame[] r11) {
        super(A00(0, 4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        this.A04 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A03 = r7;
        this.A02 = r9;
        this.A05 = r11;
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L13;
        Class<?> r4 = getClass();
        Class<?> r3 = r8.getClass();
        String[] r2 = A07;
        String r1 = r2[4];
        String r5 = r2[6];
        if (r1.charAt(30) != r5.charAt(30)) goto L10;
        String[] r6 = A07;
        r6[3] = "XcR91xLCiqA5sQGMKj3Ma8f7fza10VW6";
        r6[0] = "VJeBRgLHewbbeoWUsBxJyvYKkza9BVMl";
        if (r4 != r3) goto L13;
        ChapterFrame r9 = (ChapterFrame) r8;
        if (this.A01 == r9.A01) goto L17;
    L27:
        return false;
    L17:
        if (this.A00 != r9.A00) goto L27;
        if (this.A03 != r9.A03) goto L27;
        if (this.A02 != r9.A02) goto L27;
        if (IF.A0g(this.A04, r9.A04) == false) goto L27;
        if (Arrays.equals(this.A05, r9.A05) == false) goto L27;
        return true;
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        int result = this.A01;
        int r3 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result2 = (int) this.A03;
        int result3 = (((r3 + result2) * 31) + ((int) this.A02)) * 31;
        String r0 = this.A04;
        if (r0 == null) goto L7;
        int result4 = r0.hashCode();
    L6:
        return result3 + result4;
    L7:
        result4 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeString(this.A04);
        r6.writeInt(this.A01);
        r6.writeInt(this.A00);
        r6.writeLong(this.A03);
        r6.writeLong(this.A02);
        r6.writeInt(this.A05.length);
        Id3Frame[] r4 = this.A05;
        int r3 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r6.writeParcelable(r4[r1], 0);
        r1 = r1 + 1;
        goto L3
    }
}
