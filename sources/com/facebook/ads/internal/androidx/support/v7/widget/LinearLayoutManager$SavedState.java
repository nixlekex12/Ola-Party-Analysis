package com.facebook.ads.internal.androidx.support.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C4U;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LinearLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<LinearLayoutManager$SavedState> CREATOR = null;
    public int A00;
    public int A01;
    public boolean A02;

    static {
        CREATOR = new C4U();
    }

    public LinearLayoutManager$SavedState() {
    }

    public LinearLayoutManager$SavedState(Parcel r3) {
        this.A01 = r3.readInt();
        this.A00 = r3.readInt();
        boolean r0 = true;
        if (r3.readInt() != 1) goto L6;
    L4:
        this.A02 = r0;
        return;
    L6:
        r0 = false;
        goto L4
    }

    public LinearLayoutManager$SavedState(LinearLayoutManager$SavedState r2) {
        this.A01 = r2.A01;
        this.A00 = r2.A00;
        this.A02 = r2.A02;
    }

    public final void A00() {
        this.A01 = -1;
    }

    public final boolean A01() {
        if (this.A01 < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeInt(this.A01);
        r2.writeInt(this.A00);
        r2.writeInt(this.A02 ? 1 : 0);
    }
}
