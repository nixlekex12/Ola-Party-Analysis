package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GassResponseParcelCreator")
public final class zzfss extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfss> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    public final int zza;

    @SafeParcelable.Field(getter = "getAfmaSignalsAsBytes", id = 2, type = "byte[]")
    private zzaus zzb;
    private byte[] zzc;

    static {
        CREATOR = new zzfst();
    }

    @SafeParcelable.Constructor
    zzfss(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) byte[] r2) {
        this.zza = r1;
        this.zzc = r2;
        zzb();
    }

    private final void zzb() {
        zzaus r0 = this.zzb;
        if (r0 == null) goto L5;
    L6:
        if (r0 != null) goto L8;
    L11:
        if (r0 != null) goto L13;
    L17:
        if (r0 != null) goto L23;
        if (this.zzc != null) goto L23;
        throw new IllegalStateException("Invalid internal representation - empty");
    L23:
        throw new IllegalStateException("Impossible");
    L13:
        if (this.zzc == null) goto L17;
        throw new IllegalStateException("Invalid internal representation - full");
    L8:
        if (this.zzc != null) goto L11;
        return;
    L5:
        if (this.zzc == null) goto L6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        byte[] r7 = this.zzc;
        if (r7 != null) goto L6;
        r7 = this.zzb.zzaV();
    L6:
        SafeParcelWriter.writeByteArray(r4, 2, r7, false);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }

    public final zzaus zza() {
        if (this.zzb == null) goto L13;
    L11:
        zzb();
        return this.zzb;
    L13:
        this.zzb = zzaus.zzf(this.zzc, zzhay.zza());     // Catch: NullPointerException -> L6 Throwable -> L8
        this.zzc = null;     // Catch: NullPointerException -> L6 Throwable -> L8
    L8:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
