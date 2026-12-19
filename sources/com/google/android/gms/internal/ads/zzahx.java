package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahx extends zzahr {
    public static final Parcelable.Creator<zzahx> CREATOR = null;
    public final String zza;
    public final byte[] zzb;

    static {
        CREATOR = new zzahw();
    }

    zzahx(Parcel r3) {
        super("PRIV");
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r3.createByteArray();
    }

    public zzahx(String r2, byte[] r3) {
        super("PRIV");
        this.zza = r2;
        this.zzb = r3;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzahx.class != r5.getClass()) goto L15;
        zzahx r6 = (zzahx) r5;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L15;
        if (Arrays.equals(this.zzb, r6.zzb) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zza;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return ((r1 + 527) * 31) + Arrays.hashCode(this.zzb);
    L5:
        r1 = 0;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": owner=" + this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zza);
        r1.writeByteArray(this.zzb);
    }
}
