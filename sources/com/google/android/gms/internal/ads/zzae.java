package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae implements Comparator<zzad>, Parcelable {
    public static final Parcelable.Creator<zzae> CREATOR = null;

    @Nullable
    public final String zza;
    public final int zzb;
    private final zzad[] zzc;
    private int zzd;

    static {
        CREATOR = new zzab();
    }

    zzae(Parcel r2) {
        this.zza = r2.readString();
        zzad[] r3 = (zzad[]) r2.createTypedArray(zzad.CREATOR);
        int r0 = zzgd.zza;
        this.zzc = r3;
        this.zzb = r3.length;
    }

    private zzae(@Nullable String r1, boolean r2, zzad... r3) {
        this.zza = r1;
        if (r2 == false) goto L5;
        r3 = (zzad[]) r3.clone();
    L5:
        this.zzc = r3;
        this.zzb = r3.length;
        Arrays.sort(r3, this);
    }

    public zzae(@Nullable String r2, zzad... r3) {
        this(null, true, r3);
    }

    public zzae(List r3) {
        this(null, false, (zzad[]) r3.toArray(new zzad[0]));
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzad r3, zzad r4) {
        zzad r5 = r3;
        zzad r6 = r4;
        UUID r0 = zzo.zza;
        if (r0.equals(r5.zza) == false) goto L10;
        if (r0.equals(r6.zza) == true) goto L7;
        return 1;
    L7:
        return 0;
    L10:
        return r5.zza.compareTo(r6.zza);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzae.class != r5.getClass()) goto L15;
        zzae r6 = (zzae) r5;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L15;
        if (Arrays.equals(this.zzc, r6.zzc) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzd;
        if (r0 != 0) goto L10;
        String r1 = this.zza;
        if (r1 != null) goto L7;
        int r2 = 0;
    L8:
        int r3 = (r2 * 31) + Arrays.hashCode(this.zzc);
        this.zzd = r3;
        return r3;
    L7:
        r2 = r1.hashCode();
        goto L8
    L10:
        return r0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.zza);
        r2.writeTypedArray(this.zzc, 0);
    }

    public final zzad zza(int r2) {
        return this.zzc[r2];
    }

    @CheckResult
    public final zzae zzb(@Nullable String r4) {
        if (zzgd.zzG(this.zza, r4) == false) goto L6;
        return this;
    L6:
        return new zzae(r4, false, this.zzc);
    }
}
