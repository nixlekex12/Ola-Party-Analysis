package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ProgramResponseCreator")
public final class zzftb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzftb> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final byte[] zzb;

    @SafeParcelable.Field(id = 3)
    public final int zzc;

    static {
        CREATOR = new zzftc();
    }

    @SafeParcelable.Constructor
    zzftb(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) byte[] r2, @SafeParcelable.Param(id = 3) int r3) {
        this.zza = r1;
        if (r2 != null) goto L5;
        byte[] r4 = null;
    L6:
        this.zzb = r4;
        this.zzc = r3;
        return;
    L5:
        r4 = Arrays.copyOf(r2, r2.length);
        goto L6
    }

    public zzftb(byte[] r1, int r2) {
        this(1, null, 1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeByteArray(r4, 2, this.zzb, false);
        SafeParcelWriter.writeInt(r4, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
