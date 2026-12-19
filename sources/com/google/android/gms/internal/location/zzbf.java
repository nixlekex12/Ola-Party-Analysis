package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestInternalCreator")
@SafeParcelable.Reserved({2, 3, 4, 1000})
public final class zzbf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbf> CREATOR = null;
    static final List zza = null;

    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 1)
    final LocationRequest zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationRequestInternal.DEFAULT_CLIENTS", id = 5)
    final List zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 6)
    final String zzd;

    @SafeParcelable.Field(defaultValue = "false", id = 7)
    final boolean zze;

    @SafeParcelable.Field(defaultValue = "false", id = 8)
    final boolean zzf;

    @SafeParcelable.Field(defaultValue = "false", id = 9)
    final boolean zzg;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 10)
    final String zzh;

    @SafeParcelable.Field(defaultValue = "false", id = 11)
    final boolean zzi;

    @SafeParcelable.Field(defaultValue = "false", id = 12)
    boolean zzj;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 13)
    final String zzk;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", id = 14)
    long zzl;

    static {
        zza = Collections.emptyList();
        CREATOR = new zzbg();
    }

    @SafeParcelable.Constructor
    zzbf(@SafeParcelable.Param(id = 1) LocationRequest r1, @SafeParcelable.Param(id = 5) List r2, @Nullable @SafeParcelable.Param(id = 6) String r3, @SafeParcelable.Param(id = 7) boolean r4, @SafeParcelable.Param(id = 8) boolean r5, @SafeParcelable.Param(id = 9) boolean r6, @Nullable @SafeParcelable.Param(id = 10) String r7, @SafeParcelable.Param(id = 11) boolean r8, @SafeParcelable.Param(id = 12) boolean r9, @Nullable @SafeParcelable.Param(id = 13) String r10, @SafeParcelable.Param(id = 14) long r11) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzj = r9;
        this.zzk = r10;
        this.zzl = r11;
    }

    public static zzbf zzc(@Nullable String r13, LocationRequest r14) {
        return new zzbf(r14, zzbx.zzk(), null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof zzbf) == false) goto L26;
        zzbf r5 = (zzbf) r4;
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L26;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L26;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L26;
        if (this.zze != r5.zze) goto L26;
        if (this.zzf != r5.zzf) goto L26;
        if (this.zzg != r5.zzg) goto L26;
        if (Objects.equal(this.zzh, r5.zzh) == false) goto L26;
        if (this.zzi != r5.zzi) goto L26;
        if (this.zzj != r5.zzj) goto L26;
        if (Objects.equal(this.zzk, r5.zzk) == false) goto L26;
        return true;
    L26:
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.zzb);
        if (this.zzd == null) goto L6;
        r0.append(" tag=");
        r0.append(this.zzd);
    L6:
        if (this.zzh == null) goto L9;
        r0.append(" moduleId=");
        r0.append(this.zzh);
    L9:
        if (this.zzk == null) goto L11;
        r0.append(" contextAttributionTag=");
        r0.append(this.zzk);
    L11:
        r0.append(" hideAppOps=");
        r0.append(this.zze);
        r0.append(" clients=");
        r0.append(this.zzc);
        r0.append(" forceCoarseLocation=");
        r0.append(this.zzf);
        if (this.zzg == false) goto L15;
        r0.append(" exemptFromBackgroundThrottle");
    L15:
        if (this.zzi == false) goto L18;
        r0.append(" locationSettingsIgnored");
    L18:
        if (this.zzj == false) goto L21;
        r0.append(" inaccurateLocationsDelayed");
    L21:
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zzb, r6, false);
        SafeParcelWriter.writeTypedList(r5, 5, this.zzc, false);
        SafeParcelWriter.writeString(r5, 6, this.zzd, false);
        SafeParcelWriter.writeBoolean(r5, 7, this.zze);
        SafeParcelWriter.writeBoolean(r5, 8, this.zzf);
        SafeParcelWriter.writeBoolean(r5, 9, this.zzg);
        SafeParcelWriter.writeString(r5, 10, this.zzh, false);
        SafeParcelWriter.writeBoolean(r5, 11, this.zzi);
        SafeParcelWriter.writeBoolean(r5, 12, this.zzj);
        SafeParcelWriter.writeString(r5, 13, this.zzk, false);
        SafeParcelWriter.writeLong(r5, 14, this.zzl);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final long zza() {
        return this.zzl;
    }

    public final LocationRequest zzb() {
        return this.zzb;
    }

    @Deprecated
    public final zzbf zzd(boolean r1) {
        this.zzj = true;
        return this;
    }

    public final zzbf zze(long r6) {
        if (this.zzb.getMaxWaitTime() > this.zzb.getInterval()) goto L6;
        this.zzl = r6;
        return this;
    L6:
        long r0 = this.zzb.getInterval();
        long r2 = this.zzb.getMaxWaitTime();
        StringBuilder r7 = new StringBuilder(120);
        r7.append("could not set max age when location batching is requested, interval=");
        r7.append(r0);
        r7.append("maxWaitTime=");
        r7.append(r2);
        throw new IllegalArgumentException(r7.toString());
    }

    public final List zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        return this.zzi;
    }
}
