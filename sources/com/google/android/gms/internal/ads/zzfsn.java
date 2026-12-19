package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GassEventParcelCreator")
public final class zzfsn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfsn> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final byte[] zzb;

    static {
        CREATOR = new zzfso();
    }

    @SafeParcelable.Constructor
    zzfsn(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) byte[] r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public zzfsn(byte[] r2) {
        this(1, r2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeByteArray(r4, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
