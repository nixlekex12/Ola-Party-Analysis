package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahi extends zzahr {
    public static final Parcelable.Creator<zzahi> CREATOR = null;
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;
    public final String[] zzd;
    private final zzahr[] zze;

    static {
        CREATOR = new zzahh();
    }

    zzahi(Parcel r5) {
        super("CTOC");
        String r0 = r5.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        boolean r2 = true;
        int r3 = 0;
        if (r5.readByte() == 0) goto L5;
        boolean r4 = true;
    L6:
        this.zzb = r4;
        if (r5.readByte() != 0) goto L10;
        r2 = false;
    L10:
        this.zzc = r2;
        this.zzd = r5.createStringArray();
        int r6 = r5.readInt();
        this.zze = new zzahr[r6];
    L11:
        if (r3 >= r6) goto L13;
        this.zze[r3] = (zzahr) r5.readParcelable(zzahr.class.getClassLoader());
        r3 = r3 + 1;
        goto L11
    L13:
        return;
    L5:
        r4 = false;
        goto L6
    }

    public zzahi(String r2, boolean r3, boolean r4, String[] r5, zzahr[] r6) {
        super("CTOC");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (zzahi.class != r5.getClass()) goto L21;
        zzahi r6 = (zzahi) r5;
        if (this.zzb != r6.zzb) goto L21;
        if (this.zzc != r6.zzc) goto L21;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L21;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L21;
        if (Arrays.equals(this.zze, r6.zze) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zza;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L6:
        boolean r2 = this.zzb;
        boolean r3 = this.zzc;
        return (((((r2 ? 1 : 0) + 527) * 31) + (r3 ? 1 : 0)) * 31) + r1;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.zza);
        r5.writeByte(this.zzb ? 1 : 0);
        r5.writeByte(this.zzc ? 1 : 0);
        r5.writeStringArray(this.zzd);
        r5.writeInt(this.zze.length);
        zzahr[] r7 = this.zze;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
