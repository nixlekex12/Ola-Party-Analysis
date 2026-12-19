package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbkf;
import com.google.android.gms.internal.ads.zzbkh;
import com.google.android.gms.internal.ads.zzbuz;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzczy;
import com.google.android.gms.internal.ads.zzdhi;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdOverlayInfoCreator")
@SafeParcelable.Reserved({1})
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final zzc zza;

    @SafeParcelable.Field(getter = "getAdClickListenerAsBinder", id = 3, type = "android.os.IBinder")
    public final com.google.android.gms.ads.internal.client.zza zzb;

    @SafeParcelable.Field(getter = "getAdOverlayListenerAsBinder", id = 4, type = "android.os.IBinder")
    public final zzp zzc;

    @SafeParcelable.Field(getter = "getAdWebViewAsBinder", id = 5, type = "android.os.IBinder")
    public final zzchd zzd;

    @SafeParcelable.Field(getter = "getAppEventGmsgListenerAsBinder", id = 6, type = "android.os.IBinder")
    public final zzbkh zze;

    @NonNull
    @SafeParcelable.Field(id = 7)
    public final String zzf;

    @SafeParcelable.Field(id = 8)
    public final boolean zzg;

    @NonNull
    @SafeParcelable.Field(id = 9)
    public final String zzh;

    @SafeParcelable.Field(getter = "getLeaveApplicationListenerAsBinder", id = 10, type = "android.os.IBinder")
    public final zzaa zzi;

    @SafeParcelable.Field(id = 11)
    public final int zzj;

    @SafeParcelable.Field(id = 12)
    public final int zzk;

    @NonNull
    @SafeParcelable.Field(id = 13)
    public final String zzl;

    @NonNull
    @SafeParcelable.Field(id = 14)
    public final VersionInfoParcel zzm;

    @NonNull
    @SafeParcelable.Field(id = 16)
    public final String zzn;

    @SafeParcelable.Field(id = 17)
    public final com.google.android.gms.ads.internal.zzk zzo;

    @SafeParcelable.Field(getter = "getAdMetadataGmsgListenerAsBinder", id = 18, type = "android.os.IBinder")
    public final zzbkf zzp;

    @NonNull
    @SafeParcelable.Field(id = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String zzq;

    @NonNull
    @SafeParcelable.Field(id = 24)
    public final String zzr;

    @NonNull
    @SafeParcelable.Field(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String zzs;

    @SafeParcelable.Field(getter = "getAdFailedToShowEventEmitterAsBinder", id = AvailableCode.ERROR_NO_ACTIVITY, type = "android.os.IBinder")
    public final zzczy zzt;

    @SafeParcelable.Field(getter = "getPhysicalClickListenerAsBinder", id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP, type = "android.os.IBinder")
    public final zzdhi zzu;

    @SafeParcelable.Field(getter = "getOfflineUtilsAsBinder", id = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED, type = "android.os.IBinder")
    public final zzbuz zzv;

    @SafeParcelable.Field(id = AvailableCode.HMS_IS_SPOOF)
    public final boolean zzw;

    static {
        CREATOR = new zzo();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza r1, zzp r2, zzaa r3, zzchd r4, int r5, VersionInfoParcel r6, String r7, com.google.android.gms.ads.internal.zzk r8, String r9, String r10, String r11, zzczy r12, zzbuz r13) {
        this.zzc = r2;
        this.zzd = r4;
        zzbeg r14 = zzbep.zzaJ;
        if (((Boolean) zzba.zzc().zza(r14)).booleanValue() == false) goto L5;
        this.zzf = null;
        this.zzh = null;
    L6:
        this.zzi = null;
        this.zzj = r5;
        this.zzk = 1;
        this.zzl = null;
        this.zzm = r6;
        this.zzn = r7;
        this.zzo = r8;
        this.zzq = null;
        this.zzr = null;
        this.zzs = r11;
        this.zzt = r12;
        this.zzu = null;
        this.zzv = r13;
        this.zzw = false;
        return;
    L5:
        this.zzf = r9;
        this.zzh = r10;
        goto L6
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza r1, zzp r2, zzaa r3, zzchd r4, boolean r5, int r6, VersionInfoParcel r7, zzdhi r8, zzbuz r9) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r4;
        this.zzg = r5;
        this.zzi = r3;
        this.zzj = r6;
        this.zzk = 2;
        this.zzm = r7;
        this.zzu = r8;
        this.zzv = r9;
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza r1, zzp r2, zzbkf r3, zzbkh r4, zzaa r5, zzchd r6, boolean r7, int r8, String r9, VersionInfoParcel r10, zzdhi r11, zzbuz r12, boolean r13) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r6;
        this.zzp = r3;
        this.zze = r4;
        this.zzg = r7;
        this.zzi = r5;
        this.zzj = r8;
        this.zzk = 3;
        this.zzl = r9;
        this.zzm = r10;
        this.zzu = r11;
        this.zzv = r12;
        this.zzw = r13;
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza r1, zzp r2, zzbkf r3, zzbkh r4, zzaa r5, zzchd r6, boolean r7, int r8, String r9, String r10, VersionInfoParcel r11, zzdhi r12, zzbuz r13) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r6;
        this.zzp = r3;
        this.zze = r4;
        this.zzf = r10;
        this.zzg = r7;
        this.zzh = r9;
        this.zzi = r5;
        this.zzj = r8;
        this.zzk = 3;
        this.zzm = r11;
        this.zzu = r12;
        this.zzv = r13;
    }

    @SafeParcelable.Constructor
    AdOverlayInfoParcel(@SafeParcelable.Param(id = 2) zzc r3, @SafeParcelable.Param(id = 3) IBinder r4, @SafeParcelable.Param(id = 4) IBinder r5, @SafeParcelable.Param(id = 5) IBinder r6, @SafeParcelable.Param(id = 6) IBinder r7, @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) boolean r9, @SafeParcelable.Param(id = 9) String r10, @SafeParcelable.Param(id = 10) IBinder r11, @SafeParcelable.Param(id = 11) int r12, @SafeParcelable.Param(id = 12) int r13, @SafeParcelable.Param(id = 13) String r14, @SafeParcelable.Param(id = 14) VersionInfoParcel r15, @SafeParcelable.Param(id = 16) String r16, @SafeParcelable.Param(id = 17) com.google.android.gms.ads.internal.zzk r17, @SafeParcelable.Param(id = 18) IBinder r18, @SafeParcelable.Param(id = ConnectionResult.SERVICE_MISSING_PERMISSION) String r19, @SafeParcelable.Param(id = 24) String r20, @SafeParcelable.Param(id = AvailableCode.ERROR_ON_ACTIVITY_RESULT) String r21, @SafeParcelable.Param(id = AvailableCode.ERROR_NO_ACTIVITY) IBinder r22, @SafeParcelable.Param(id = AvailableCode.USER_IGNORE_PREVIOUS_POPUP) IBinder r23, @SafeParcelable.Param(id = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED) IBinder r24, @SafeParcelable.Param(id = AvailableCode.HMS_IS_SPOOF) boolean r25) {
        this.zza = r3;
        this.zzb = (com.google.android.gms.ads.internal.client.zza) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r4));
        this.zzc = (zzp) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r5));
        this.zzd = (zzchd) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r6));
        this.zzp = (zzbkf) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r18));
        this.zze = (zzbkh) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r7));
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = (zzaa) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r11));
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzo = r17;
        this.zzq = r19;
        this.zzr = r20;
        this.zzs = r21;
        this.zzt = (zzczy) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r22));
        this.zzu = (zzdhi) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r23));
        this.zzv = (zzbuz) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r24));
        this.zzw = r25;
    }

    public AdOverlayInfoParcel(zzc r1, com.google.android.gms.ads.internal.client.zza r2, zzp r3, zzaa r4, VersionInfoParcel r5, zzchd r6, zzdhi r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r6;
        this.zzi = r4;
        this.zzj = -1;
        this.zzk = 4;
        this.zzm = r5;
        this.zzu = r7;
    }

    public AdOverlayInfoParcel(zzp r1, zzchd r2, int r3, VersionInfoParcel r4) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzj = 1;
        this.zzm = r4;
        this.zzk = 1;
    }

    public AdOverlayInfoParcel(zzchd r1, VersionInfoParcel r2, String r3, String r4, int r5, zzbuz r6) {
        this.zzd = r1;
        this.zzj = 14;
        this.zzk = 5;
        this.zzm = r2;
        this.zzq = r3;
        this.zzr = r4;
        this.zzv = r6;
    }

    @Nullable
    public static AdOverlayInfoParcel zza(@NonNull Intent r2) {
        Bundle r3 = r2.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");     // Catch: Exception -> L5
        r3.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());     // Catch: Exception -> L5
        return (AdOverlayInfoParcel) r3.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
    L5:
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        zzc r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, r0, r6, false);
        SafeParcelWriter.writeIBinder(r5, 3, ObjectWrapper.wrap(this.zzb).asBinder(), false);
        SafeParcelWriter.writeIBinder(r5, 4, ObjectWrapper.wrap(this.zzc).asBinder(), false);
        SafeParcelWriter.writeIBinder(r5, 5, ObjectWrapper.wrap(this.zzd).asBinder(), false);
        SafeParcelWriter.writeIBinder(r5, 6, ObjectWrapper.wrap(this.zze).asBinder(), false);
        SafeParcelWriter.writeString(r5, 7, this.zzf, false);
        SafeParcelWriter.writeBoolean(r5, 8, this.zzg);
        SafeParcelWriter.writeString(r5, 9, this.zzh, false);
        SafeParcelWriter.writeIBinder(r5, 10, ObjectWrapper.wrap(this.zzi).asBinder(), false);
        SafeParcelWriter.writeInt(r5, 11, this.zzj);
        SafeParcelWriter.writeInt(r5, 12, this.zzk);
        SafeParcelWriter.writeString(r5, 13, this.zzl, false);
        SafeParcelWriter.writeParcelable(r5, 14, this.zzm, r6, false);
        SafeParcelWriter.writeString(r5, 16, this.zzn, false);
        SafeParcelWriter.writeParcelable(r5, 17, this.zzo, r6, false);
        SafeParcelWriter.writeIBinder(r5, 18, ObjectWrapper.wrap(this.zzp).asBinder(), false);
        SafeParcelWriter.writeString(r5, 19, this.zzq, false);
        SafeParcelWriter.writeString(r5, 24, this.zzr, false);
        SafeParcelWriter.writeString(r5, 25, this.zzs, false);
        SafeParcelWriter.writeIBinder(r5, 26, ObjectWrapper.wrap(this.zzt).asBinder(), false);
        SafeParcelWriter.writeIBinder(r5, 27, ObjectWrapper.wrap(this.zzu).asBinder(), false);
        SafeParcelWriter.writeIBinder(r5, 28, ObjectWrapper.wrap(this.zzv).asBinder(), false);
        SafeParcelWriter.writeBoolean(r5, 29, this.zzw);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
