package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzhb implements Parcelable.Creator {
    zzhb() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r18) {
        AutocompleteActivityMode r4 = (AutocompleteActivityMode) r18.readParcelable(zzhj.class.getClassLoader());
        zzjq r5 = zzjq.zzj(r18.readArrayList(Place.Field.class.getClassLoader()));
        zzhh r6 = (zzhh) r18.readParcelable(zzhj.class.getClassLoader());
        if (r18.readInt() != 0) goto L5;
        String r7 = r18.readString();
    L7:
        if (r18.readInt() != 0) goto L9;
        String r8 = r18.readString();
    L11:
        return new zzhc(r4, r5, r6, r7, r8, (LocationBias) r18.readParcelable(zzhj.class.getClassLoader()), (LocationRestriction) r18.readParcelable(zzhj.class.getClassLoader()), zzjq.zzj(r18.readArrayList(String.class.getClassLoader())), (TypeFilter) r18.readParcelable(zzhj.class.getClassLoader()), zzjq.zzj(r18.readArrayList(String.class.getClassLoader())), r18.readInt(), r18.readInt());
    L9:
        r8 = null;
        goto L11
    L5:
        r7 = null;
        goto L7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzhc[r1];
    }
}
