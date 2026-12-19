package com.facebook.ads.internal.exoplayer2.thirdparty.trackselection;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3313Gb;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DefaultTrackSelector$SelectionOverride implements Parcelable {
    public static String[] A03;
    public static final Parcelable.Creator<DefaultTrackSelector$SelectionOverride> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int[] A02;

    static {
        A03 = new String[]{"Z0k84yM14BA3gV5k4qvg9corFz2zrnp2", "LyVgnTKlO93P", "Lrm9De6QFxdw1rOieAEooiVPXIfHEHHH", "jPs7p3uxLkENERl9tqkebFstBaORc0oK", "vqT51a5x0j5ytPTkDPLMzcqyC", "3pPmT4zmhrCTAmQUqKmatgDtu6XMk4b0", "gxEEylJ16LLQ1hiZBg8Vc9PC9IfAGKkF", "EFhO"};
        CREATOR = new C3313Gb();
    }

    public DefaultTrackSelector$SelectionOverride(Parcel r2) {
        this.A00 = r2.readInt();
        int r0 = r2.readByte();
        this.A01 = r0;
        int[] r1 = new int[r0];
        this.A02 = r1;
        r2.readIntArray(r1);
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
        DefaultTrackSelector$SelectionOverride r7 = (DefaultTrackSelector$SelectionOverride) r6;
        int r3 = this.A00;
        if (A03[5].charAt(0) != '3') goto L13;
        A03[7] = "TF3O";
        if (r3 == r7.A00) goto L17;
    L19:
        return false;
    L17:
        if (Arrays.equals(this.A02, r7.A02) == false) goto L19;
        return true;
    L13:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (this.A00 * 31) + Arrays.hashCode(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.A00);
        r2.writeInt(this.A02.length);
        r2.writeIntArray(this.A02);
    }
}
