package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "GoogleCertificatesQueryCreator")
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = null;

    @SafeParcelable.Field(getter = "getCallingPackage", id = 1)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingCertificateBinder", id = 2, type = "android.os.IBinder")
    private final zzj zzb;

    @SafeParcelable.Field(getter = "getAllowTestKeys", id = 3)
    private final boolean zzc;

    @SafeParcelable.Field(defaultValue = "false", getter = "getIgnoreTestKeysOverride", id = 4)
    private final boolean zzd;

    static {
        CREATOR = new zzt();
    }

    @SafeParcelable.Constructor
    zzs(@SafeParcelable.Param(id = 1) String r3, @SafeParcelable.Param(id = 2) @Nullable IBinder r4, @SafeParcelable.Param(id = 3) boolean r5, @SafeParcelable.Param(id = 4) boolean r6) {
        this.zza = r3;
        zzk r7 = null;
        if (r4 != null) goto L16;
    L14:
        this.zzb = r7;
        this.zzc = r5;
        this.zzd = r6;
        return;
    L16:
        IObjectWrapper r8 = com.google.android.gms.common.internal.zzz.zzg(r4).zzd();     // Catch: RemoteException -> L12
        if (r8 != null) goto L8;
        byte[] r9 = null;
    L9:
        if (r9 == null) goto L11;
        r7 = new zzk(r9);
        goto L14
    L11:
        Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
        goto L14
    L8:
        r9 = (byte[]) ObjectWrapper.unwrap(r8);
    L12:
        e = move-exception;
        Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
        goto L14
    }

    zzs(String r1, @Nullable zzj r2, boolean r3, boolean r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, r6, false);
        zzj r7 = this.zzb;
        if (r7 != null) goto L5;
        Log.w("GoogleCertificatesQuery", "certificate binder is null");
        r7 = null;
    L5:
        SafeParcelWriter.writeIBinder(r4, 2, r7, false);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.writeBoolean(r4, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
