package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3253Dn;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static byte[] A02;
    public static String[] A03;
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = null;
    public final String A00;
    public final String A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{11, 17, 68, 67, 93, 12};
    }

    static {
        A03 = new String[]{"SMzvxfBZNpFPtfhvCBNmxD5w5RZcFBHf", "ufm7DpG", "Uhgkugih78JCocZjliGLzLJI0JX97Wlp", "g9R3AZoZMQhVmKmsbmBYkyJs5Pvw", "3l4kBC2eMJfnpmpmOBC7pUzvvOmAScoF", "Nq", "iHYmFrwEGttvvV0G9MdeYy5oFPuwvwLA", "VbrIvN9oxWukUpyvbjswc4wHfKykQdOC"};
        A01();
        CREATOR = new C3253Dn();
    }

    public UrlLinkFrame(Parcel r2) {
        super(r2.readString());
        this.A00 = r2.readString();
        this.A01 = r2.readString();
    }

    public UrlLinkFrame(String r1, String r2, String r3) {
        super(r1);
        this.A00 = r2;
        this.A01 = r3;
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
        UrlLinkFrame r6 = (UrlLinkFrame) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L17:
        return false;
    L13:
        if (IF.A0g(this.A00, r6.A00) == false) goto L17;
        if (IF.A0g(this.A01, r6.A01) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int r2 = ((17 * 31) + result) * 31;
        String r0 = this.A00;
        int result2 = 0;
        if (r0 == null) goto L12;
        int result3 = r0.hashCode();
    L5:
        int r3 = (r2 + result3) * 31;
        String r1 = this.A01;
        if (r1 == null) goto L8;
        result2 = r1.hashCode();
    L8:
        int r4 = r3 + result2;
        if (A03[6].charAt(5) != 'r') goto L11;
        String[] r5 = A03;
        r5[7] = "iVk9cRAeh9K6nojMUGV2Esaoop3Vky3R";
        r5[4] = "iTOhXmgm6y1CYwjPHSdC5IBbJuUiDD8Y";
        return r4;
    L11:
        throw new RuntimeException();
    L12:
        result3 = 0;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 6, 69) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeString(this.A00);
        r2.writeString(this.A01);
    }
}
