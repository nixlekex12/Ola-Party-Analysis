package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "GetServiceRequestCreator")
@SafeParcelable.Reserved({9})
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = null;
    static final Scope[] zza = null;
    static final Feature[] zzb = null;

    @SafeParcelable.VersionField(id = 1)
    final int zzc;

    @SafeParcelable.Field(id = 2)
    final int zzd;

    @SafeParcelable.Field(id = 3)
    final int zze;

    @SafeParcelable.Field(id = 4)
    String zzf;

    @Nullable
    @SafeParcelable.Field(id = 5)
    IBinder zzg;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_SCOPES", id = 6)
    Scope[] zzh;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.Bundle()", id = 7)
    Bundle zzi;

    @Nullable
    @SafeParcelable.Field(id = 8)
    Account zzj;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_FEATURES", id = 10)
    Feature[] zzk;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_FEATURES", id = 11)
    Feature[] zzl;

    @SafeParcelable.Field(id = 12)
    final boolean zzm;

    @SafeParcelable.Field(defaultValue = "0", id = 13)
    final int zzn;

    @SafeParcelable.Field(getter = "isRequestingTelemetryConfiguration", id = 14)
    boolean zzo;

    @Nullable
    @SafeParcelable.Field(getter = "getAttributionTag", id = 15)
    private final String zzp;

    static {
        CREATOR = new zzn();
        zza = new Scope[0];
        zzb = new Feature[0];
    }

    @SafeParcelable.Constructor
    GetServiceRequest(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2, @SafeParcelable.Param(id = 3) int r3, @SafeParcelable.Param(id = 4) String r4, @Nullable @SafeParcelable.Param(id = 5) IBinder r5, @SafeParcelable.Param(id = 6) Scope[] r6, @SafeParcelable.Param(id = 7) Bundle r7, @Nullable @SafeParcelable.Param(id = 8) Account r8, @SafeParcelable.Param(id = 10) Feature[] r9, @SafeParcelable.Param(id = 11) Feature[] r10, @SafeParcelable.Param(id = 12) boolean r11, @SafeParcelable.Param(id = 13) int r12, @SafeParcelable.Param(id = 14) boolean r13, @Nullable @SafeParcelable.Param(id = 15) String r14) {
        if (r6 != null) goto L5;
        r6 = zza;
    L5:
        if (r7 != null) goto L7;
        r7 = new Bundle();
    L7:
        if (r9 != null) goto L9;
        r9 = zzb;
    L9:
        if (r10 != null) goto L11;
        r10 = zzb;
    L11:
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
        if ("com.google.android.gms".equals(r4) == false) goto L14;
        this.zzf = "com.google.android.gms";
    L16:
        if (r1 >= 2) goto L21;
        if (r5 == null) goto L19;
        Account r15 = AccountAccessor.getAccountBinderSafe(IAccountAccessor.Stub.asInterface(r5));
    L20:
        this.zzj = r15;
    L22:
        this.zzh = r6;
        this.zzi = r7;
        this.zzk = r9;
        this.zzl = r10;
        this.zzm = r11;
        this.zzn = r12;
        this.zzo = r13;
        this.zzp = r14;
        return;
    L19:
        r15 = null;
        goto L20
    L21:
        this.zzg = r5;
        this.zzj = r8;
        goto L22
    L14:
        this.zzf = r4;
        goto L16
    }

    @NonNull
    @KeepForSdk
    public Bundle getExtraArgs() {
        return this.zzi;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r1, int r2) {
        zzn.zza(this, r1, r2);
    }

    @Nullable
    public final String zza() {
        return this.zzp;
    }
}
