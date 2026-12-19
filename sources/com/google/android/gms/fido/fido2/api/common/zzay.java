package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
public final enum zzay extends Enum<zzay> implements Parcelable {
    public static final Parcelable.Creator<zzay> CREATOR = null;
    public static final zzay zza = null;
    public static final zzay zzb = null;
    public static final zzay zzc = null;
    private static final /* synthetic */ zzay[] zzd = null;

    @NonNull
    private final String zze;

    static {
        zzay r0 = new zzay("USER_VERIFICATION_REQUIRED", 0, "required");
        zza = r0;
        zzay r1 = new zzay("USER_VERIFICATION_PREFERRED", 1, "preferred");
        zzb = r1;
        zzay r3 = new zzay("USER_VERIFICATION_DISCOURAGED", 2, "discouraged");
        zzc = r3;
        zzd = new zzay[]{r0, r1, r3};
        CREATOR = new zzaw();
    }

    private zzay(@NonNull String r1, int r2, String r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzay[] values() {
        return (zzay[]) zzd.clone();
    }

    public static zzay zza(String r5) throws zzax {
        zzay[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        zzay r3 = r0[r2];
        if (r5.equals(r3.zze) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new zzax(r5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zze);
    }
}
