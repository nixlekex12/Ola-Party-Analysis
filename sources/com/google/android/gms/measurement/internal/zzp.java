package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 17, 20})
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final String zza;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @Nullable
    @SafeParcelable.Field(id = 5)
    public final String zzd;

    @SafeParcelable.Field(id = 6)
    public final long zze;

    @SafeParcelable.Field(id = 7)
    public final long zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zzg;

    @SafeParcelable.Field(defaultValue = "true", id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(id = 12)
    public final String zzk;

    @SafeParcelable.Field(id = 13)
    public final long zzl;

    @SafeParcelable.Field(id = 14)
    public final long zzm;

    @SafeParcelable.Field(id = 15)
    public final int zzn;

    @SafeParcelable.Field(defaultValue = "true", id = 16)
    public final boolean zzo;

    @SafeParcelable.Field(id = 18)
    public final boolean zzp;

    @Nullable
    @SafeParcelable.Field(id = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String zzq;

    @Nullable
    @SafeParcelable.Field(id = 21)
    public final Boolean zzr;

    @SafeParcelable.Field(id = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final long zzs;

    @Nullable
    @SafeParcelable.Field(id = 23)
    public final List zzt;

    @Nullable
    @SafeParcelable.Field(id = 24)
    public final String zzu;

    @SafeParcelable.Field(defaultValue = "", id = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String zzv;

    @SafeParcelable.Field(defaultValue = "", id = AvailableCode.ERROR_NO_ACTIVITY)
    public final String zzw;

    @Nullable
    @SafeParcelable.Field(id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final String zzx;

    static {
        CREATOR = new zzq();
    }

    zzp(@Nullable String r6, @Nullable String r7, @Nullable String r8, long r9, @Nullable String r11, long r12, long r14, @Nullable String r16, boolean r17, boolean r18, @Nullable String r19, long r20, long r22, int r24, boolean r25, boolean r26, @Nullable String r27, @Nullable Boolean r28, long r29, @Nullable List r31, @Nullable String r32, String r33, String r34, @Nullable String r35) {
        Preconditions.checkNotEmpty(r6);
        this.zza = r6;
        if (true == TextUtils.isEmpty(r7)) goto L5;
        String r1 = r7;
    L6:
        this.zzb = r1;
        this.zzc = r8;
        this.zzj = r9;
        this.zzd = r11;
        this.zze = r12;
        this.zzf = r14;
        this.zzg = r16;
        this.zzh = r17;
        this.zzi = r18;
        this.zzk = r19;
        this.zzl = r20;
        this.zzm = r22;
        this.zzn = r24;
        this.zzo = r25;
        this.zzp = r26;
        this.zzq = r27;
        this.zzr = r28;
        this.zzs = r29;
        this.zzt = r31;
        this.zzu = null;
        this.zzv = r33;
        this.zzw = r34;
        this.zzx = r35;
        return;
    L5:
        r1 = null;
        goto L6
    }

    @SafeParcelable.Constructor
    zzp(@Nullable @SafeParcelable.Param(id = 2) String r4, @Nullable @SafeParcelable.Param(id = 3) String r5, @Nullable @SafeParcelable.Param(id = 4) String r6, @Nullable @SafeParcelable.Param(id = 5) String r7, @SafeParcelable.Param(id = 6) long r8, @SafeParcelable.Param(id = 7) long r10, @Nullable @SafeParcelable.Param(id = 8) String r12, @SafeParcelable.Param(id = 9) boolean r13, @SafeParcelable.Param(id = 10) boolean r14, @SafeParcelable.Param(id = 11) long r15, @Nullable @SafeParcelable.Param(id = 12) String r17, @SafeParcelable.Param(id = 13) long r18, @SafeParcelable.Param(id = 14) long r20, @SafeParcelable.Param(id = 15) int r22, @SafeParcelable.Param(id = 16) boolean r23, @SafeParcelable.Param(id = 18) boolean r24, @Nullable @SafeParcelable.Param(id = ConnectionResult.SERVICE_MISSING_PERMISSION) String r25, @Nullable @SafeParcelable.Param(id = 21) Boolean r26, @SafeParcelable.Param(id = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE) long r27, @Nullable @SafeParcelable.Param(id = 23) List r29, @Nullable @SafeParcelable.Param(id = 24) String r30, @SafeParcelable.Param(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT) String r31, @SafeParcelable.Param(id = AvailableCode.ERROR_NO_ACTIVITY) String r32, @SafeParcelable.Param(id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP) String r33) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzj = r15;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r10;
        this.zzg = r12;
        this.zzh = r13;
        this.zzi = r14;
        this.zzk = r17;
        this.zzl = r18;
        this.zzm = r20;
        this.zzn = r22;
        this.zzo = r23;
        this.zzp = r24;
        this.zzq = r25;
        this.zzr = r26;
        this.zzs = r27;
        this.zzt = r29;
        this.zzu = r30;
        this.zzv = r31;
        this.zzw = r32;
        this.zzx = r33;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, this.zza, false);
        SafeParcelWriter.writeString(r5, 3, this.zzb, false);
        SafeParcelWriter.writeString(r5, 4, this.zzc, false);
        SafeParcelWriter.writeString(r5, 5, this.zzd, false);
        SafeParcelWriter.writeLong(r5, 6, this.zze);
        SafeParcelWriter.writeLong(r5, 7, this.zzf);
        SafeParcelWriter.writeString(r5, 8, this.zzg, false);
        SafeParcelWriter.writeBoolean(r5, 9, this.zzh);
        SafeParcelWriter.writeBoolean(r5, 10, this.zzi);
        SafeParcelWriter.writeLong(r5, 11, this.zzj);
        SafeParcelWriter.writeString(r5, 12, this.zzk, false);
        SafeParcelWriter.writeLong(r5, 13, this.zzl);
        SafeParcelWriter.writeLong(r5, 14, this.zzm);
        SafeParcelWriter.writeInt(r5, 15, this.zzn);
        SafeParcelWriter.writeBoolean(r5, 16, this.zzo);
        SafeParcelWriter.writeBoolean(r5, 18, this.zzp);
        SafeParcelWriter.writeString(r5, 19, this.zzq, false);
        SafeParcelWriter.writeBooleanObject(r5, 21, this.zzr, false);
        SafeParcelWriter.writeLong(r5, 22, this.zzs);
        SafeParcelWriter.writeStringList(r5, 23, this.zzt, false);
        SafeParcelWriter.writeString(r5, 24, this.zzu, false);
        SafeParcelWriter.writeString(r5, 25, this.zzv, false);
        SafeParcelWriter.writeString(r5, 26, this.zzw, false);
        SafeParcelWriter.writeString(r5, 27, this.zzx, false);
        SafeParcelWriter.finishObjectHeader(r5, r7);
    }
}
