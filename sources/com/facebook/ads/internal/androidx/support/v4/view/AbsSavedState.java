package com.facebook.ads.internal.androidx.support.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AnonymousClass32;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbsSavedState implements Parcelable {
    public static byte[] A01;
    public static final AbsSavedState A02 = null;
    public static final Parcelable.Creator<AbsSavedState> CREATOR = null;
    public final Parcelable A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 43);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{49, 55, 50, 39, 48, 17, 54, 35, 54, 39, 98, 47, 55, 49, 54, 98, 44, 45, 54, 98, 32, 39, 98, 44, 55, 46, 46};
    }

    static {
        A01();
        A02 = new AnonymousClass1();
        CREATOR = new AnonymousClass32();
    }

    public AbsSavedState() {
        this.A00 = null;
    }

    public AbsSavedState(Parcel r2, ClassLoader r3) {
        Parcelable superState = r2.readParcelable(r3);
        if (superState == null) goto L6;
    L4:
        this.A00 = superState;
        return;
    L6:
        superState = A02;
        goto L4
    }

    public AbsSavedState(Parcelable r4) {
        if (r4 == null) goto L10;
        if (r4 == A02) goto L8;
    L6:
        this.A00 = r4;
        return;
    L8:
        r4 = null;
        goto L6
    L10:
        throw new IllegalArgumentException(A00(0, 27, LocationRequest.PRIORITY_NO_POWER));
    }

    public /* synthetic */ AbsSavedState(AnonymousClass1 r1) {
        this();
    }

    public final Parcelable A02() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(this.A00, r3);
    }
}
