package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3247Dd;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = null;
    public final byte[] A00;

    static {
        CREATOR = new C3247Dd();
    }

    public BinaryFrame(Parcel r2) {
        super(r2.readString());
        this.A00 = r2.createByteArray();
    }

    public BinaryFrame(String r1, byte[] r2) {
        super(r1);
        this.A00 = r2;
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
        BinaryFrame r6 = (BinaryFrame) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A00, r6.A00) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        return (((17 * 31) + result) * 31) + Arrays.hashCode(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.A00);
        r2.writeByteArray(this.A00);
    }
}
