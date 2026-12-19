package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@KeepName
public final class BinderWrapper implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<BinderWrapper> CREATOR = null;
    private final IBinder zza;

    static {
        CREATOR = new zzh();
    }

    @KeepForSdk
    public BinderWrapper(@NonNull IBinder r1) {
        this.zza = r1;
    }

    /* synthetic */ BinderWrapper(Parcel r1, zzi r2) {
        this.zza = r1.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeStrongBinder(this.zza);
    }
}
