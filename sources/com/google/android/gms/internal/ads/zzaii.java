package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaii implements Parcelable {
    public static final Parcelable.Creator<zzaii> CREATOR = null;
    public static final Comparator zza = null;
    public final long zzb;
    public final long zzc;
    public final int zzd;

    static {
        zza = new zzaig();
        CREATOR = new zzaih();
    }

    public zzaii(long r2, long r4, int r6) {
        if (r2 >= r4) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzd(r0);
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r6;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L17:
        return false;
    L8:
        if (zzaii.class != r8.getClass()) goto L17;
        zzaii r9 = (zzaii) r8;
        if (this.zzb != r9.zzb) goto L17;
        if (this.zzc != r9.zzc) goto L17;
        if (this.zzd != r9.zzd) goto L17;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        return String.format(Locale.US, "Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.zzb);
        r3.writeLong(this.zzc);
        r3.writeInt(this.zzd);
    }
}
