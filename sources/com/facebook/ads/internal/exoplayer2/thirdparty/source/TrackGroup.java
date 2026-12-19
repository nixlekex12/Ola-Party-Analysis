package com.facebook.ads.internal.exoplayer2.thirdparty.source;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.redexgen.X.AbstractC3336Ha;
import com.facebook.ads.redexgen.X.FJ;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TrackGroup implements Parcelable {
    public static String[] A03;
    public static final Parcelable.Creator<TrackGroup> CREATOR = null;
    public int A00;
    public final int A01;
    public final Format[] A02;

    static {
        A03 = new String[]{"", "NMittKxTOqnCpR0XVNiGFQTgWBdVnSBQ", "6q2S2IWbxt3Au5KHDEjHre", "yesKExk412D9rxhfpJlSlvbFBwA7zIdr", "", "HTCNZO0GmLRgbnlHCzceXp", "rqCvvFRkFLctqovtMSwPdniKfX3FbXhx", "eUM"};
        CREATOR = new FJ();
    }

    public TrackGroup(Parcel r4) {
        int r0 = r4.readInt();
        this.A01 = r0;
        this.A02 = new Format[r0];
        int r2 = 0;
    L3:
        int i = this.A01;
        if (r2 >= i) goto L6;
        this.A02[r2] = (Format) r4.readParcelable(Format.class.getClassLoader());
        r2 = r2 + 1;
        goto L3
    }

    public TrackGroup(Format... r2) {
        if (r2.length <= 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A02 = r2;
        this.A01 = r2.length;
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final int A00(Format r4) {
        int r2 = 0;
    L3:
        Format[] r1 = this.A02;
        int i = r1.length;
        if (r2 >= i) goto L9;
        if (r4 == r1[r2]) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return r2;
    L9:
        return -1;
    }

    public final Format A01(int r2) {
        return this.A02[r2];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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
        TrackGroup r6 = (TrackGroup) r5;
        if (this.A01 == r6.A01) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A02, r6.A02) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L8;
        if (A03[0].length() == 29) goto L10;
        A03[6] = "7PEwa6COELc4k3zf5JXJInB5hEQAk2SR";
        int result = Arrays.hashCode(this.A02);
        this.A00 = (17 * 31) + result;
        goto L8
    L10:
        throw new RuntimeException();
    L8:
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeInt(this.A01);
        int r3 = 0;
    L3:
        int r4 = this.A01;
        String[] r2 = A03;
        String r1 = r2[2];
        String r0 = r2[5];
        int r5 = r1.length();
        int i = r0.length();
        if (r5 != i) goto L6;
        A03[6] = "BrTDzXvstLX2a3jCZEwFRrav1URrTsvk";
        if (r3 >= r4) goto L10;
        r6.writeParcelable(this.A02[r3], 0);
        r3 = r3 + 1;
        goto L3
    L10:
        return;
    L6:
        throw new RuntimeException();
    }
}
