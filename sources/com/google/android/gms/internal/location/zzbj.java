package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.Geofence;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
@SafeParcelable.Class(creator = "ParcelableGeofenceCreator")
@SafeParcelable.Reserved({1000})
public final class zzbj extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzbj> CREATOR = null;

    @SafeParcelable.Field(getter = "getRequestId", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getExpirationTime", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getType", id = 3)
    private final short zzc;

    @SafeParcelable.Field(getter = "getLatitude", id = 4)
    private final double zzd;

    @SafeParcelable.Field(getter = "getLongitude", id = 5)
    private final double zze;

    @SafeParcelable.Field(getter = "getRadius", id = 6)
    private final float zzf;

    @SafeParcelable.Field(getter = "getTransitionTypes", id = 7)
    private final int zzg;

    @SafeParcelable.Field(defaultValue = "0", getter = "getNotificationResponsiveness", id = 8)
    private final int zzh;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLoiteringDelay", id = 9)
    private final int zzi;

    static {
        CREATOR = new zzbk();
    }

    @SafeParcelable.Constructor
    public zzbj(@SafeParcelable.Param(id = 1) String r4, @SafeParcelable.Param(id = 7) int r5, @SafeParcelable.Param(id = 3) short r6, @SafeParcelable.Param(id = 4) double r7, @SafeParcelable.Param(id = 5) double r9, @SafeParcelable.Param(id = 6) float r11, @SafeParcelable.Param(id = 2) long r12, @SafeParcelable.Param(id = 8) int r14, @SafeParcelable.Param(id = 9) int r15) {
        if (r4 != null) goto L5;
    L29:
        String r8 = String.valueOf(r4);
        if (r8.length() == 0) goto L32;
        String r10 = "requestId is null or too long: ".concat(r8);
    L34:
        throw new IllegalArgumentException(r10);
    L32:
        r10 = new String("requestId is null or too long: ");
        goto L34
    L5:
        if (r4.length() > 100) goto L29;
        if (r11 > 0.0f) goto L10;
        StringBuilder r13 = new StringBuilder(31);
        r13.append("invalid radius: ");
        r13.append(r11);
        throw new IllegalArgumentException(r13.toString());
    L10:
        if (r7 <= 90.0d) goto L12;
    L25:
        StringBuilder r16 = new StringBuilder(42);
        r16.append("invalid latitude: ");
        r16.append(r7);
        throw new IllegalArgumentException(r16.toString());
    L12:
        if (r7 < (-90.0d)) goto L25;
        if (r9 <= 180.0d) goto L16;
    L23:
        StringBuilder r17 = new StringBuilder(43);
        r17.append("invalid longitude: ");
        r17.append(r9);
        throw new IllegalArgumentException(r17.toString());
    L16:
        if (r9 < (-180.0d)) goto L23;
        int r0 = r5 & 7;
        if (r0 == 0) goto L21;
        this.zzc = r6;
        this.zza = r4;
        this.zzd = r7;
        this.zze = r9;
        this.zzf = r11;
        this.zzb = r12;
        this.zzg = r0;
        this.zzh = r14;
        this.zzi = r15;
        return;
    L21:
        StringBuilder r18 = new StringBuilder(46);
        r18.append("No supported transition specified: ");
        r18.append(r5);
        throw new IllegalArgumentException(r18.toString());
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzbj) == false) goto L16;
        zzbj r9 = (zzbj) r8;
        if (this.zzf != r9.zzf) goto L16;
        if (this.zzd != r9.zzd) goto L16;
        if (this.zze != r9.zze) goto L16;
        if (this.zzc != r9.zzc) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // com.google.android.gms.location.Geofence
    public final long getExpirationTime() {
        return this.zzb;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLatitude() {
        return this.zzd;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getLoiteringDelay() {
        return this.zzi;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLongitude() {
        return this.zze;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    @Override // com.google.android.gms.location.Geofence
    public final float getRadius() {
        return this.zzf;
    }

    @Override // com.google.android.gms.location.Geofence
    public final String getRequestId() {
        return this.zza;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long r0 = Double.doubleToLongBits(this.zzd);
        long r2 = Double.doubleToLongBits(this.zze);
        return ((((((((((int) (r0 ^ (r0 >>> 32))) + 31) * 31) + ((int) (r2 ^ (r2 >>> 32)))) * 31) + Float.floatToIntBits(this.zzf)) * 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        Locale r0 = Locale.US;
        Object[] r1 = new Object[9];
        short r2 = this.zzc;
        if (r2 == (-1)) goto L7;
        if (r2 == 1) goto L6;
        String r3 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L8:
        r1[0] = r3;
        r1[1] = this.zza.replaceAll("\\p{C}", "?");
        r1[2] = Integer.valueOf(this.zzg);
        r1[3] = Double.valueOf(this.zzd);
        r1[4] = Double.valueOf(this.zze);
        r1[5] = Float.valueOf(this.zzf);
        r1[6] = Integer.valueOf(this.zzh / 1000);
        r1[7] = Integer.valueOf(this.zzi);
        r1[8] = Long.valueOf(this.zzb);
        return String.format(r0, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", r1);
    L6:
        r3 = "CIRCLE";
        goto L8
    L7:
        r3 = "INVALID";
        goto L8
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, this.zza, false);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeShort(r4, 3, this.zzc);
        SafeParcelWriter.writeDouble(r4, 4, this.zzd);
        SafeParcelWriter.writeDouble(r4, 5, this.zze);
        SafeParcelWriter.writeFloat(r4, 6, this.zzf);
        SafeParcelWriter.writeInt(r4, 7, this.zzg);
        SafeParcelWriter.writeInt(r4, 8, this.zzh);
        SafeParcelWriter.writeInt(r4, 9, this.zzi);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
