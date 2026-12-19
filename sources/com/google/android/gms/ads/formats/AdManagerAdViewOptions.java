package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbjm;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdManagerAdViewOptionsCreator")
public final class AdManagerAdViewOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AdManagerAdViewOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getManualImpressionsEnabled", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getDelayedBannerAdListenerBinder", id = 2)
    private final IBinder zzb;

    public static final class Builder {
        private boolean zza;

        public Builder() {
        }

        static /* bridge */ /* synthetic */ boolean zza(Builder r0) {
            return r0.zza;
        }

        @NonNull
        public AdManagerAdViewOptions build() {
            return new AdManagerAdViewOptions(this, null);
        }

        @NonNull
        public Builder setManualImpressionsEnabled(boolean r1) {
            this.zza = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzc();
    }

    /* synthetic */ AdManagerAdViewOptions(Builder r1, zzb r2) {
        this.zza = Builder.zza(r1);
        this.zzb = null;
    }

    @SafeParcelable.Constructor
    AdManagerAdViewOptions(@SafeParcelable.Param(id = 1) boolean r1, @Nullable @SafeParcelable.Param(id = 2) IBinder r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public boolean getManualImpressionsEnabled() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, getManualImpressionsEnabled());
        SafeParcelWriter.writeIBinder(r4, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @Nullable
    public final zzbjm zza() {
        IBinder r0 = this.zzb;
        if (r0 != null) goto L7;
        return null;
    L7:
        return zzbjl.zzb(r0);
    }
}
