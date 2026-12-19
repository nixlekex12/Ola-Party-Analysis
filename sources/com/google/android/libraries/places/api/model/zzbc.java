package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc extends zzw {
    public static final Parcelable.Creator<zzbc> CREATOR = null;

    static {
        CREATOR = new zzbb();
    }

    zzbc(@Nullable String r1, @Nullable String r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        if (getCompoundCode() != null) goto L5;
        r3.writeInt(1);
    L7:
        if (getGlobalCode() != null) goto L10;
        r3.writeInt(1);
        return;
    L10:
        r3.writeInt(0);
        r3.writeString(getGlobalCode());
        return;
    L5:
        r3.writeInt(0);
        r3.writeString(getCompoundCode());
        goto L7
    }
}
