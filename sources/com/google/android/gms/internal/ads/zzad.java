package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class zzad implements Parcelable {
    public static final Parcelable.Creator<zzad> CREATOR = null;
    public final UUID zza;

    @Nullable
    public final String zzb;
    public final String zzc;

    @Nullable
    public final byte[] zzd;
    private int zze;

    static {
        CREATOR = new zzac();
    }

    zzad(Parcel r6) {
        this.zza = new UUID(r6.readLong(), r6.readLong());
        this.zzb = r6.readString();
        String r0 = r6.readString();
        int r1 = zzgd.zza;
        this.zzc = r0;
        this.zzd = r6.createByteArray();
    }

    public zzad(UUID r1, @Nullable String r2, String r3, @Nullable byte[] r4) {
        r1.getClass();
        this.zza = r1;
        this.zzb = null;
        this.zzc = zzcg.zze(r3);
        this.zzd = r4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r5) {
        if ((r5 instanceof zzad) == true) goto L6;
        return false;
    L6:
        if (r5 != this) goto L8;
        return true;
    L8:
        zzad r6 = (zzad) r5;
        if (zzgd.zzG(this.zzb, r6.zzb) == true) goto L11;
    L17:
        return false;
    L11:
        if (zzgd.zzG(this.zzc, r6.zzc) == false) goto L17;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L17;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zze;
        if (r0 != 0) goto L10;
        int r1 = this.zza.hashCode() * 31;
        String r2 = this.zzb;
        if (r2 != null) goto L7;
        int r3 = 0;
    L8:
        int r4 = ((((r1 + r3) * 31) + this.zzc.hashCode()) * 31) + Arrays.hashCode(this.zzd);
        this.zze = r4;
        return r4;
    L7:
        r3 = r2.hashCode();
        goto L8
    L10:
        return r0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.zza.getMostSignificantBits());
        r3.writeLong(this.zza.getLeastSignificantBits());
        r3.writeString(this.zzb);
        r3.writeString(this.zzc);
        r3.writeByteArray(this.zzd);
    }
}
