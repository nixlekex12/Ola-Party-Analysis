package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzhc extends zzha {
    public static final Parcelable.Creator<zzhc> CREATOR = null;

    static {
        CREATOR = new zzhb();
    }

    zzhc(AutocompleteActivityMode r1, zzjq r2, zzhh r3, @Nullable String r4, @Nullable String r5, @Nullable LocationBias r6, @Nullable LocationRestriction r7, zzjq r8, @Nullable TypeFilter r9, zzjq r10, int r11, int r12) {
        super(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        r4.writeParcelable(zzh(), r5);
        r4.writeList(zzj());
        r4.writeParcelable(zzf(), r5);
        if (zzm() != null) goto L5;
        r4.writeInt(1);
    L7:
        if (zzl() != null) goto L9;
        r4.writeInt(1);
    L10:
        r4.writeParcelable(zzc(), r5);
        r4.writeParcelable(zzd(), r5);
        r4.writeList(zzi());
        r4.writeParcelable(zze(), r5);
        r4.writeList(zzk());
        r4.writeInt(zza());
        r4.writeInt(zzb());
        return;
    L9:
        r4.writeInt(0);
        r4.writeString(zzl());
        goto L10
    L5:
        r4.writeInt(0);
        r4.writeString(zzm());
        goto L7
    }
}
