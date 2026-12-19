package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ResolveAccountResponseCreator")
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @Nullable
    @SafeParcelable.Field(id = 2)
    final IBinder zab;

    @SafeParcelable.Field(getter = "getConnectionResult", id = 3)
    private final ConnectionResult zac;

    @SafeParcelable.Field(getter = "getSaveDefaultAccount", id = 4)
    private final boolean zad;

    @SafeParcelable.Field(getter = "isFromCrossClientAuth", id = 5)
    private final boolean zae;

    static {
        CREATOR = new zaw();
    }

    @SafeParcelable.Constructor
    zav(@SafeParcelable.Param(id = 1) int r1, @Nullable @SafeParcelable.Param(id = 2) IBinder r2, @SafeParcelable.Param(id = 3) ConnectionResult r3, @SafeParcelable.Param(id = 4) boolean r4, @SafeParcelable.Param(id = 5) boolean r5) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
        this.zad = r4;
        this.zae = r5;
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof zav) == true) goto L11;
        return false;
    L11:
        zav r6 = (zav) r5;
        if (this.zac.equals(r6.zac) == true) goto L14;
    L16:
        return false;
    L14:
        if (Objects.equal(zab(), r6.zab()) == false) goto L16;
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zaa);
        SafeParcelWriter.writeIBinder(r5, 2, this.zab, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zac, r6, false);
        SafeParcelWriter.writeBoolean(r5, 4, this.zad);
        SafeParcelWriter.writeBoolean(r5, 5, this.zae);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final ConnectionResult zaa() {
        return this.zac;
    }

    @Nullable
    public final IAccountAccessor zab() {
        IBinder r0 = this.zab;
        if (r0 != null) goto L7;
        return null;
    L7:
        return IAccountAccessor.Stub.asInterface(r0);
    }

    public final boolean zac() {
        return this.zad;
    }

    public final boolean zad() {
        return this.zae;
    }
}
