package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhh extends Enum<zzhh> implements Parcelable {
    public static final Parcelable.Creator<zzhh> CREATOR = null;
    public static final zzhh zza = null;
    public static final zzhh zzb = null;
    private static final /* synthetic */ zzhh[] zzc = null;

    static {
        zzhh r0 = new zzhh("FRAGMENT", 0);
        zza = r0;
        zzhh r1 = new zzhh("INTENT", 1);
        zzb = r1;
        zzc = new zzhh[]{r0, r1};
        CREATOR = new zzhg();
    }

    private zzhh(String r1, int r2) {
        super(r1, r2);
    }

    public static zzhh valueOf(String r1) {
        return (zzhh) Enum.valueOf(zzhh.class, r1);
    }

    public static zzhh[] values() {
        return (zzhh[]) zzc.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(name());
    }
}
