package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaij implements zzcc {
    public static final Parcelable.Creator<zzaij> CREATOR = null;
    public final List zza;

    static {
        CREATOR = new zzaif();
    }

    public zzaij(List r9) {
        this.zza = r9;
        boolean r1 = false;
        if (r9.isEmpty() == true) goto L12;
        long r3 = ((zzaii) r9.get(0)).zzc;
        int r0 = 1;
    L7:
        if (r0 >= r9.size()) goto L12;
        if (((zzaii) r9.get(r0)).zzb < r3) goto L10;
        r3 = ((zzaii) r9.get(r0)).zzc;
        r0 = r0 + 1;
        goto L7
    L10:
        r1 = true;
    L12:
        zzeq.zzd(!r1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (zzaij.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzaij) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeList(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
