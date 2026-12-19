package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RewardItemParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzbyt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbyt> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final int zzb;

    static {
        CREATOR = new zzbyu();
    }

    @SafeParcelable.Constructor
    public zzbyt(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Nullable
    public static zzbyt zza(JSONArray r4) throws JSONException {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length() != 0) goto L7;
        return null;
    L7:
        return new zzbyt(r4.getJSONObject(0).optString("rb_type"), r4.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r4 instanceof zzbyt) == false) goto L13;
        zzbyt r5 = (zzbyt) r4;
        if (Objects.equal(this.zza, r5.zza) == false) goto L13;
        int r1 = this.zzb;
        int r6 = r5.zzb;
        if (Objects.equal(Integer.valueOf(r1), Integer.valueOf(r6)) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, Integer.valueOf(this.zzb)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, r6, false);
        SafeParcelWriter.writeInt(r4, 3, this.zzb);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
