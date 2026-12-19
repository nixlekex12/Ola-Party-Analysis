package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", id = 5)
    private final int zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingPackages", id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", id = 18)
    private final boolean zzo;

    static {
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    WakeLockEvent(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) long r5, @SafeParcelable.Param(id = 11) int r7, @SafeParcelable.Param(id = 4) String r8, @SafeParcelable.Param(id = 5) int r9, @SafeParcelable.Param(id = 6) @Nullable List r10, @SafeParcelable.Param(id = 12) String r11, @SafeParcelable.Param(id = 8) long r12, @SafeParcelable.Param(id = 14) int r14, @SafeParcelable.Param(id = 10) String r15, @SafeParcelable.Param(id = 13) String r16, @SafeParcelable.Param(id = 15) float r17, @SafeParcelable.Param(id = 16) long r18, @SafeParcelable.Param(id = 17) String r20, @SafeParcelable.Param(id = 18) boolean r21) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r15;
        this.zzf = r20;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r14;
        this.zzl = r16;
        this.zzm = r17;
        this.zzn = r18;
        this.zzo = r21;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zza);
        SafeParcelWriter.writeLong(r5, 2, this.zzb);
        SafeParcelWriter.writeString(r5, 4, this.zzd, false);
        SafeParcelWriter.writeInt(r5, 5, this.zzg);
        SafeParcelWriter.writeStringList(r5, 6, this.zzh, false);
        SafeParcelWriter.writeLong(r5, 8, this.zzj);
        SafeParcelWriter.writeString(r5, 10, this.zze, false);
        SafeParcelWriter.writeInt(r5, 11, this.zzc);
        SafeParcelWriter.writeString(r5, 12, this.zzi, false);
        SafeParcelWriter.writeString(r5, 13, this.zzl, false);
        SafeParcelWriter.writeInt(r5, 14, this.zzk);
        SafeParcelWriter.writeFloat(r5, 15, this.zzm);
        SafeParcelWriter.writeLong(r5, 16, this.zzn);
        SafeParcelWriter.writeString(r5, 17, this.zzf, false);
        SafeParcelWriter.writeBoolean(r5, 18, this.zzo);
        SafeParcelWriter.finishObjectHeader(r5, r7);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String zzc() {
        List r0 = this.zzh;
        String r1 = "";
        if (r0 != null) goto L5;
        String r2 = "";
    L6:
        int r3 = this.zzk;
        String r4 = this.zze;
        String r5 = this.zzl;
        float r6 = this.zzm;
        String r7 = this.zzf;
        int r8 = this.zzg;
        String r9 = this.zzd;
        boolean r10 = this.zzo;
        StringBuilder r11 = new StringBuilder();
        r11.append("\t");
        r11.append(r9);
        r11.append("\t");
        r11.append(r8);
        r11.append("\t");
        r11.append(r2);
        r11.append("\t");
        r11.append(r3);
        r11.append("\t");
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        r11.append(r4);
        r11.append("\t");
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        r11.append(r5);
        r11.append("\t");
        r11.append(r6);
        r11.append("\t");
        if (r7 == null) goto L16;
        r1 = r7;
    L16:
        r11.append(r1);
        r11.append("\t");
        r11.append(r10);
        return r11.toString();
    L5:
        r2 = TextUtils.join(",", r0);
        goto L6
    }
}
