package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum TypeFilter extends Enum<TypeFilter> implements Parcelable {

    @RecentlyNonNull
    public static final TypeFilter ADDRESS = null;

    @RecentlyNonNull
    public static final TypeFilter CITIES = null;

    @RecentlyNonNull
    public static final Parcelable.Creator<TypeFilter> CREATOR = null;

    @RecentlyNonNull
    public static final TypeFilter ESTABLISHMENT = null;

    @RecentlyNonNull
    public static final TypeFilter GEOCODE = null;

    @RecentlyNonNull
    public static final TypeFilter REGIONS = null;
    private static final /* synthetic */ TypeFilter[] zza = null;

    static {
        TypeFilter r0 = new TypeFilter("ADDRESS", 0);
        ADDRESS = r0;
        TypeFilter r1 = new TypeFilter("CITIES", 1);
        CITIES = r1;
        TypeFilter r3 = new TypeFilter("ESTABLISHMENT", 2);
        ESTABLISHMENT = r3;
        TypeFilter r5 = new TypeFilter("GEOCODE", 3);
        GEOCODE = r5;
        TypeFilter r7 = new TypeFilter("REGIONS", 4);
        REGIONS = r7;
        zza = new TypeFilter[]{r0, r1, r3, r5, r7};
        CREATOR = new zzbw();
    }

    private TypeFilter(String r1, int r2) {
        super(r1, r2);
    }

    @RecentlyNonNull
    public static TypeFilter valueOf(@RecentlyNonNull String r1) {
        return (TypeFilter) Enum.valueOf(TypeFilter.class, r1);
    }

    @RecentlyNonNull
    public static TypeFilter[] values() {
        return (TypeFilter[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
        r1.writeString(name());
    }
}
