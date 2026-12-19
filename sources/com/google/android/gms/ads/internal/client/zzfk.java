package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "VideoOptionsParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzfk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfk> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final boolean zza;

    @SafeParcelable.Field(id = 3)
    public final boolean zzb;

    @SafeParcelable.Field(id = 4)
    public final boolean zzc;

    static {
        CREATOR = new zzfl();
    }

    public zzfk(VideoOptions r3) {
        this(r3.getStartMuted(), r3.getCustomControlsRequested(), r3.getClickToExpandRequested());
    }

    @SafeParcelable.Constructor
    public zzfk(@SafeParcelable.Param(id = 2) boolean r1, @SafeParcelable.Param(id = 3) boolean r2, @SafeParcelable.Param(id = 4) boolean r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        boolean r5 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeBoolean(r3, 2, r5);
        SafeParcelWriter.writeBoolean(r3, 3, this.zzb);
        SafeParcelWriter.writeBoolean(r3, 4, this.zzc);
        SafeParcelWriter.finishObjectHeader(r3, r0);
    }
}
