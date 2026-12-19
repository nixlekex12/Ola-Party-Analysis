package com.google.android.gms.ads.internal.client;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdRequestParcelCreator")
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    @Deprecated
    public final long zzb;

    @SafeParcelable.Field(id = 3)
    public final Bundle zzc;

    @SafeParcelable.Field(id = 4)
    @Deprecated
    public final int zzd;

    @SafeParcelable.Field(id = 5)
    public final List zze;

    @SafeParcelable.Field(id = 6)
    public final boolean zzf;

    @SafeParcelable.Field(id = 7)
    public final int zzg;

    @SafeParcelable.Field(id = 8)
    public final boolean zzh;

    @SafeParcelable.Field(id = 9)
    public final String zzi;

    @SafeParcelable.Field(id = 10)
    public final zzfh zzj;

    @SafeParcelable.Field(id = 11)
    public final Location zzk;

    @SafeParcelable.Field(id = 12)
    public final String zzl;

    @SafeParcelable.Field(id = 13)
    public final Bundle zzm;

    @SafeParcelable.Field(id = 14)
    public final Bundle zzn;

    @SafeParcelable.Field(id = 15)
    public final List zzo;

    @SafeParcelable.Field(id = 16)
    public final String zzp;

    @SafeParcelable.Field(id = 17)
    public final String zzq;

    @SafeParcelable.Field(id = 18)
    @Deprecated
    public final boolean zzr;

    @Nullable
    @SafeParcelable.Field(id = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final zzc zzs;

    @SafeParcelable.Field(id = 20)
    public final int zzt;

    @Nullable
    @SafeParcelable.Field(id = 21)
    public final String zzu;

    @SafeParcelable.Field(id = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List zzv;

    @SafeParcelable.Field(id = 23)
    public final int zzw;

    @Nullable
    @SafeParcelable.Field(id = 24)
    public final String zzx;

    @SafeParcelable.Field(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final int zzy;

    @SafeParcelable.Field(id = AvailableCode.ERROR_NO_ACTIVITY)
    public final long zzz;

    static {
        CREATOR = new zzn();
    }

    @SafeParcelable.Constructor
    public zzl(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) long r5, @SafeParcelable.Param(id = 3) Bundle r7, @SafeParcelable.Param(id = 4) int r8, @SafeParcelable.Param(id = 5) List r9, @SafeParcelable.Param(id = 6) boolean r10, @SafeParcelable.Param(id = 7) int r11, @SafeParcelable.Param(id = 8) boolean r12, @SafeParcelable.Param(id = 9) String r13, @SafeParcelable.Param(id = 10) zzfh r14, @SafeParcelable.Param(id = 11) Location r15, @SafeParcelable.Param(id = 12) String r16, @SafeParcelable.Param(id = 13) Bundle r17, @SafeParcelable.Param(id = 14) Bundle r18, @SafeParcelable.Param(id = 15) List r19, @SafeParcelable.Param(id = 16) String r20, @SafeParcelable.Param(id = 17) String r21, @SafeParcelable.Param(id = 18) boolean r22, @SafeParcelable.Param(id = ConnectionResult.SERVICE_MISSING_PERMISSION) zzc r23, @SafeParcelable.Param(id = 20) int r24, @Nullable @SafeParcelable.Param(id = 21) String r25, @SafeParcelable.Param(id = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE) List r26, @SafeParcelable.Param(id = 23) int r27, @SafeParcelable.Param(id = 24) String r28, @SafeParcelable.Param(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT) int r29, @SafeParcelable.Param(id = AvailableCode.ERROR_NO_ACTIVITY) long r30) {
        this.zza = r4;
        this.zzb = r5;
        if (r7 != null) goto L5;
        Bundle r1 = new Bundle();
    L6:
        this.zzc = r1;
        this.zzd = r8;
        this.zze = r9;
        this.zzf = r10;
        this.zzg = r11;
        this.zzh = r12;
        this.zzi = r13;
        this.zzj = r14;
        this.zzk = r15;
        this.zzl = r16;
        if (r17 != null) goto L9;
        Bundle r2 = new Bundle();
    L10:
        this.zzm = r2;
        this.zzn = r18;
        this.zzo = r19;
        this.zzp = r20;
        this.zzq = r21;
        this.zzr = r22;
        this.zzs = r23;
        this.zzt = r24;
        this.zzu = r25;
        if (r26 != null) goto L13;
        List r3 = new ArrayList();
    L14:
        this.zzv = r3;
        this.zzw = r27;
        this.zzx = r28;
        this.zzy = r29;
        this.zzz = r30;
        return;
    L13:
        r3 = r26;
        goto L14
    L9:
        r2 = r17;
        goto L10
    L5:
        r1 = r7;
        goto L6
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof zzl) == true) goto L5;
        return false;
    L5:
        zzl r8 = (zzl) r7;
        if (this.zza == r8.zza) goto L8;
    L57:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L57;
        if (com.google.android.gms.ads.internal.util.client.zzn.zza(this.zzc, r8.zzc) == false) goto L57;
        if (this.zzd != r8.zzd) goto L57;
        if (Objects.equal(this.zze, r8.zze) == false) goto L57;
        if (this.zzf != r8.zzf) goto L57;
        if (this.zzg != r8.zzg) goto L57;
        if (this.zzh != r8.zzh) goto L57;
        if (Objects.equal(this.zzi, r8.zzi) == false) goto L57;
        if (Objects.equal(this.zzj, r8.zzj) == false) goto L57;
        if (Objects.equal(this.zzk, r8.zzk) == false) goto L57;
        if (Objects.equal(this.zzl, r8.zzl) == false) goto L57;
        if (com.google.android.gms.ads.internal.util.client.zzn.zza(this.zzm, r8.zzm) == false) goto L57;
        if (com.google.android.gms.ads.internal.util.client.zzn.zza(this.zzn, r8.zzn) == false) goto L57;
        if (Objects.equal(this.zzo, r8.zzo) == false) goto L57;
        if (Objects.equal(this.zzp, r8.zzp) == false) goto L57;
        if (Objects.equal(this.zzq, r8.zzq) == false) goto L57;
        if (this.zzr != r8.zzr) goto L57;
        if (this.zzt != r8.zzt) goto L57;
        if (Objects.equal(this.zzu, r8.zzu) == false) goto L57;
        if (Objects.equal(this.zzv, r8.zzv) == false) goto L57;
        if (this.zzw != r8.zzw) goto L57;
        if (Objects.equal(this.zzx, r8.zzx) == false) goto L57;
        if (this.zzy != r8.zzy) goto L57;
        if (this.zzz != r8.zzz) goto L57;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc, Integer.valueOf(this.zzd), this.zze, Boolean.valueOf(this.zzf), Integer.valueOf(this.zzg), Boolean.valueOf(this.zzh), this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, Boolean.valueOf(this.zzr), Integer.valueOf(this.zzt), this.zzu, this.zzv, Integer.valueOf(this.zzw), this.zzx, Integer.valueOf(this.zzy), Long.valueOf(this.zzz)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r0);
        SafeParcelWriter.writeLong(r5, 2, this.zzb);
        SafeParcelWriter.writeBundle(r5, 3, this.zzc, false);
        SafeParcelWriter.writeInt(r5, 4, this.zzd);
        SafeParcelWriter.writeStringList(r5, 5, this.zze, false);
        SafeParcelWriter.writeBoolean(r5, 6, this.zzf);
        SafeParcelWriter.writeInt(r5, 7, this.zzg);
        SafeParcelWriter.writeBoolean(r5, 8, this.zzh);
        SafeParcelWriter.writeString(r5, 9, this.zzi, false);
        SafeParcelWriter.writeParcelable(r5, 10, this.zzj, r6, false);
        SafeParcelWriter.writeParcelable(r5, 11, this.zzk, r6, false);
        SafeParcelWriter.writeString(r5, 12, this.zzl, false);
        SafeParcelWriter.writeBundle(r5, 13, this.zzm, false);
        SafeParcelWriter.writeBundle(r5, 14, this.zzn, false);
        SafeParcelWriter.writeStringList(r5, 15, this.zzo, false);
        SafeParcelWriter.writeString(r5, 16, this.zzp, false);
        SafeParcelWriter.writeString(r5, 17, this.zzq, false);
        SafeParcelWriter.writeBoolean(r5, 18, this.zzr);
        SafeParcelWriter.writeParcelable(r5, 19, this.zzs, r6, false);
        SafeParcelWriter.writeInt(r5, 20, this.zzt);
        SafeParcelWriter.writeString(r5, 21, this.zzu, false);
        SafeParcelWriter.writeStringList(r5, 22, this.zzv, false);
        SafeParcelWriter.writeInt(r5, 23, this.zzw);
        SafeParcelWriter.writeString(r5, 24, this.zzx, false);
        SafeParcelWriter.writeInt(r5, 25, this.zzy);
        SafeParcelWriter.writeLong(r5, 26, this.zzz);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
