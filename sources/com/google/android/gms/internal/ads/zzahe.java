package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahe extends zzahr {
    public static final Parcelable.Creator<zzahe> CREATOR = null;
    public final byte[] zza;

    static {
        CREATOR = new zzahd();
    }

    zzahe(Parcel r3) {
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        super(r0);
        this.zza = r3.createByteArray();
    }

    public zzahe(String r1, byte[] r2) {
        super(r1);
        this.zza = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzahe.class != r5.getClass()) goto L15;
        zzahe r6 = (zzahe) r5;
        if (this.zzf.equals(r6.zzf) == false) goto L15;
        if (Arrays.equals(this.zza, r6.zza) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzf.hashCode() + 527;
        return (r0 * 31) + Arrays.hashCode(this.zza);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zzf);
        r1.writeByteArray(this.zza);
    }
}
