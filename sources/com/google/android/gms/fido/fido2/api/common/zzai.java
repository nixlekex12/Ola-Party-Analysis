package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PrfExtensionCreator")
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getEvaluationPoints", id = 1)
    private final byte[][] zza;

    static {
        CREATOR = new zzaj();
    }

    @SafeParcelable.Constructor
    public zzai(@NonNull @SafeParcelable.Param(id = 1) byte[][] r6) {
        if (r6 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2);
        if (1 == ((r6.length & 1) ^ 1)) goto L9;
        boolean r3 = false;
    L10:
        Preconditions.checkArgument(r3);
        int r4 = 0;
    L12:
        if (r4 >= r6.length) goto L31;
        if (r4 != 0) goto L15;
    L18:
        boolean r5 = true;
    L19:
        Preconditions.checkArgument(r5);
        int r7 = r4 + 1;
        if (r6[r7] == null) goto L22;
        boolean r8 = true;
    L23:
        Preconditions.checkArgument(r8);
        int r9 = r6[r7].length;
        if (r9 != 32) goto L26;
    L29:
        boolean r10 = true;
    L30:
        Preconditions.checkArgument(r10);
        r4 = r4 + 2;
        goto L12
    L26:
        if (r9 == 64) goto L29;
        r10 = false;
        goto L30
    L22:
        r8 = false;
        goto L23
    L15:
        if (r6[r4] != null) goto L18;
        r5 = false;
        goto L19
    L31:
        this.zza = r6;
        return;
    L9:
        r3 = true;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r2) {
        if ((r2 instanceof zzai) == true) goto L7;
        return false;
    L7:
        return Arrays.deepEquals(this.zza, ((zzai) r2).zza);
    }

    public final int hashCode() {
        byte[][] r0 = this.zza;
        int r1 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r4 = r4 ^ Objects.hashCode(new Object[]{r0[r3]});
        r3 = r3 + 1;
        goto L3
    L5:
        return r4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArrayArray(r4, 1, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
