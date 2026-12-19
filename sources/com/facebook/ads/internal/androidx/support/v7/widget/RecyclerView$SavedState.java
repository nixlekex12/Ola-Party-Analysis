package com.facebook.ads.internal.androidx.support.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState;
import com.facebook.ads.redexgen.X.AbstractC30464o;
import com.facebook.ads.redexgen.X.C30554y;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class RecyclerView$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<RecyclerView$SavedState> CREATOR = null;
    public Parcelable A00;

    static {
        CREATOR = new C30554y();
    }

    public RecyclerView$SavedState(Parcel r2, ClassLoader r3) {
        super(r2, r3);
        if (r3 == null) goto L6;
    L4:
        this.A00 = r2.readParcelable(r3);
        return;
    L6:
        r3 = AbstractC30464o.class.getClassLoader();
        goto L4
    }

    public RecyclerView$SavedState(Parcelable r1) {
        super(r1);
    }

    public final void A03(RecyclerView$SavedState r2) {
        this.A00 = r2.A00;
    }

    @Override // com.facebook.ads.internal.androidx.support.v4.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        super.writeToParcel(r3, r4);
        r3.writeParcelable(this.A00, 0);
    }
}
