package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdLauncherIntentInfoCreator")
@SafeParcelable.Reserved({1})
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final String zzb;

    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @SafeParcelable.Field(id = 5)
    public final String zzd;

    @SafeParcelable.Field(id = 6)
    public final String zze;

    @SafeParcelable.Field(id = 7)
    public final String zzf;

    @SafeParcelable.Field(id = 8)
    public final String zzg;

    @SafeParcelable.Field(id = 9)
    public final Intent zzh;

    @SafeParcelable.Field(getter = "getLaunchIntentListenerAsBinder", id = 10, type = "android.os.IBinder")
    public final zzy zzi;

    @SafeParcelable.Field(id = 11)
    public final boolean zzj;

    static {
        CREATOR = new zzb();
    }

    public zzc(Intent r12, zzy r13) {
        this(null, null, null, null, null, null, null, r12, ObjectWrapper.wrap(r13).asBinder(), false);
    }

    @SafeParcelable.Constructor
    public zzc(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) String r3, @SafeParcelable.Param(id = 5) String r4, @SafeParcelable.Param(id = 6) String r5, @SafeParcelable.Param(id = 7) String r6, @SafeParcelable.Param(id = 8) String r7, @SafeParcelable.Param(id = 9) Intent r8, @SafeParcelable.Param(id = 10) IBinder r9, @SafeParcelable.Param(id = 11) boolean r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = (zzy) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r9));
        this.zzj = r10;
    }

    public zzc(String r13, String r14, String r15, String r16, String r17, String r18, String r19, zzy r20) {
        this(r13, r14, r15, r16, r17, r18, r19, null, ObjectWrapper.wrap(r20).asBinder(), false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        String r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, r0, false);
        SafeParcelWriter.writeString(r5, 3, this.zzb, false);
        SafeParcelWriter.writeString(r5, 4, this.zzc, false);
        SafeParcelWriter.writeString(r5, 5, this.zzd, false);
        SafeParcelWriter.writeString(r5, 6, this.zze, false);
        SafeParcelWriter.writeString(r5, 7, this.zzf, false);
        SafeParcelWriter.writeString(r5, 8, this.zzg, false);
        SafeParcelWriter.writeParcelable(r5, 9, this.zzh, r6, false);
        SafeParcelWriter.writeIBinder(r5, 10, ObjectWrapper.wrap(this.zzi).asBinder(), false);
        SafeParcelWriter.writeBoolean(r5, 11, this.zzj);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
