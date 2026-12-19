package com.google.android.gms.common.server.response;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @KeepForSdk
    public FastSafeParcelableJsonResponse() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @KeepForSdk
    public boolean equals(@Nullable Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (this != r6) goto L9;
        return true;
    L9:
        if (getClass().isInstance(r6) == true) goto L11;
        return false;
    L11:
        FastJsonResponse r7 = (FastJsonResponse) r6;
        Iterator<FastJsonResponse.Field<?, ?>> r2 = getFieldMappings().values().iterator();
    L13:
        if (r2.hasNext() == false) goto L24;
        FastJsonResponse.Field<?, ?> r3 = r2.next();
        if (isFieldSet(r3) == true) goto L17;
        if (r7.isFieldSet(r3) == false) goto L13;
        return false;
    L17:
        if (r7.isFieldSet(r3) == false) goto L20;
        if (Objects.equal(getFieldValue(r3), r7.getFieldValue(r3)) == true) goto L13;
    L20:
        return false;
    L24:
        return true;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    @VisibleForTesting
    public Object getValueObject(@NonNull String r1) {
        return null;
    }

    @KeepForSdk
    public int hashCode() {
        Iterator<FastJsonResponse.Field<?, ?>> r0 = getFieldMappings().values().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        FastJsonResponse.Field<?, ?> r2 = r0.next();
        if (isFieldSet(r2) == false) goto L4;
        r1 = (r1 * 31) + Preconditions.checkNotNull(getFieldValue(r2)).hashCode();
        goto L4
    L8:
        return r1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @VisibleForTesting
    public boolean isPrimitiveFieldSet(@NonNull String r1) {
        return false;
    }

    @NonNull
    @KeepForSdk
    public byte[] toByteArray() {
        Parcel r0 = Parcel.obtain();
        writeToParcel(r0, 0);
        byte[] r1 = r0.marshall();
        r0.recycle();
        return r1;
    }
}
