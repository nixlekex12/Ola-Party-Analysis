package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RecordConsentByConsentResultResponseCreator")
public final class zag extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zag> CREATOR = null;

    @SafeParcelable.Field(getter = "getGrantedScopes", id = 1)
    private final List zaa;

    @Nullable
    @SafeParcelable.Field(getter = "getToken", id = 2)
    private final String zab;

    static {
        CREATOR = new zah();
    }

    @SafeParcelable.Constructor
    public zag(@SafeParcelable.Param(id = 1) List r1, @Nullable @SafeParcelable.Param(id = 2) String r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        if (this.zab == null) goto L7;
        return Status.RESULT_SUCCESS;
    L7:
        return Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeStringList(r4, 1, this.zaa, false);
        SafeParcelWriter.writeString(r4, 2, this.zab, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
