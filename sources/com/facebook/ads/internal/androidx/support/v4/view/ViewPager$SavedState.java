package com.facebook.ads.internal.androidx.support.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C30123f;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewPager$SavedState extends AbsSavedState {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<ViewPager$SavedState> CREATOR = null;
    public int A00;
    public Parcelable A01;
    public ClassLoader A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 31);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {26, 74, 85, 73, 83, 78, 83, 85, 84, 7, 104, 92, 79, 73, 67, 75, 64, 90, 126, 79, 73, 75, 92, 0, 125, 79, 88, 75, 74, 125, 90, 79, 90, 75, 85, 110};
        if (A04[0].length() == 0) goto L7;
        String[] r2 = A04;
        r2[4] = "6MXMF3gfP26OkwGb8wx6s6o6EzMLPjev";
        r2[6] = "tN9YMGevxJBQbN1CuNoijuB9DRrwOltB";
        A03 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"AuWUrmLwM7GJPOP8rAuSpECd", "zFZ56n4eT6FX9g05wYbCu7I1KdVlhoN5", "3SSlkU9NidmbZe3U4TW9jjT4o2WSslgz", "APX54tRZsJmOx3lXT4kxzRZl5L0Cy1ng", "WyhnJgw7sEVfHQ6PVTSepOeMPj7Mc4Ks", "C9gBfAnfslWjb6MmPGJedCbgsvPnDQHc", "ftNuqlGlWzKSfY1f2k31BPROKX0YPmxK", "PuGcjbCEvSEVXUJBdaZJQ0xYiuJzE14G"};
        A02();
        CREATOR = new C30123f();
    }

    public ViewPager$SavedState(Parcel r2, ClassLoader r3) {
        super(r2, r3);
        if (r3 != null) goto L5;
        r3 = getClass().getClassLoader();
    L5:
        this.A00 = r2.readInt();
        this.A01 = r2.readParcelable(r3);
        this.A02 = r3;
    }

    public ViewPager$SavedState(Parcelable r1) {
        super(r1);
    }

    public final String toString() {
        return A01(10, 25, 49) + Integer.toHexString(System.identityHashCode(this)) + A01(0, 10, 37) + this.A00 + A01(35, 1, 12);
    }

    @Override // com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        super.writeToParcel(r2, r3);
        r2.writeInt(this.A00);
        r2.writeParcelable(this.A01, r3);
    }
}
