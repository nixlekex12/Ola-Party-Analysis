package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzca;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbjm;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PublisherAdViewOptionsCreator")
@Deprecated
public final class PublisherAdViewOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublisherAdViewOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getManualImpressionsEnabled", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getAppEventListenerBinder", id = 2, type = "android.os.IBinder")
    private final zzcb zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getDelayedBannerAdListenerBinder", id = 3)
    private final IBinder zzc;

    @Deprecated
    public static final class Builder {

        @Nullable
        private ShouldDelayBannerRenderingListener zza;

        public Builder() {
        }

        @NonNull
        @KeepForSdk
        public Builder setShouldDelayBannerRenderingListener(@NonNull ShouldDelayBannerRenderingListener r1) {
            this.zza = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzh();
    }

    @SafeParcelable.Constructor
    PublisherAdViewOptions(@SafeParcelable.Param(id = 1) boolean r1, @Nullable @SafeParcelable.Param(id = 2) IBinder r2, @Nullable @SafeParcelable.Param(id = 3) IBinder r3) {
        this.zza = r1;
        if (r2 == null) goto L5;
        zzcb r4 = zzca.zzd(r2);
    L6:
        this.zzb = r4;
        this.zzc = r3;
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, this.zza);
        zzcb r0 = this.zzb;
        if (r0 != null) goto L5;
        IBinder r1 = null;
    L6:
        SafeParcelWriter.writeIBinder(r4, 2, r1, false);
        SafeParcelWriter.writeIBinder(r4, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
        return;
    L5:
        r1 = r0.asBinder();
        goto L6
    }

    @Nullable
    public final zzcb zza() {
        return this.zzb;
    }

    @Nullable
    public final zzbjm zzb() {
        IBinder r0 = this.zzc;
        if (r0 != null) goto L7;
        return null;
    L7:
        return zzbjl.zzb(r0);
    }

    public final boolean zzc() {
        return this.zza;
    }
}
