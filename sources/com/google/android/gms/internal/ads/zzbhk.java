package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "NativeAdOptionsParcelCreator")
public final class zzbhk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbhk> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final boolean zzb;

    @SafeParcelable.Field(id = 3)
    public final int zzc;

    @SafeParcelable.Field(id = 4)
    public final boolean zzd;

    @SafeParcelable.Field(id = 5)
    public final int zze;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final com.google.android.gms.ads.internal.client.zzfk zzf;

    @SafeParcelable.Field(id = 7)
    public final boolean zzg;

    @SafeParcelable.Field(id = 8)
    public final int zzh;

    @SafeParcelable.Field(id = 9)
    public final int zzi;

    @SafeParcelable.Field(id = 10)
    public final boolean zzj;

    @SafeParcelable.Field(id = 11)
    public final int zzk;

    static {
        CREATOR = new zzbhl();
    }

    @SafeParcelable.Constructor
    public zzbhk(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) boolean r2, @SafeParcelable.Param(id = 3) int r3, @SafeParcelable.Param(id = 4) boolean r4, @SafeParcelable.Param(id = 5) int r5, @SafeParcelable.Param(id = 6) com.google.android.gms.ads.internal.client.zzfk r6, @SafeParcelable.Param(id = 7) boolean r7, @SafeParcelable.Param(id = 8) int r8, @SafeParcelable.Param(id = 9) int r9, @SafeParcelable.Param(id = 10) boolean r10, @SafeParcelable.Param(id = 11) int r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzj = r10;
        this.zzi = r9;
        this.zzk = r11;
    }

    @Deprecated
    public zzbhk(@NonNull NativeAdOptions r13) {
        boolean r2 = r13.shouldReturnUrlsForImageAssets();
        int r3 = r13.getImageOrientation();
        boolean r4 = r13.shouldRequestMultipleImages();
        int r5 = r13.getAdChoicesPlacement();
        if (r13.getVideoOptions() == null) goto L5;
        com.google.android.gms.ads.internal.client.zzfk r0 = new com.google.android.gms.ads.internal.client.zzfk(r13.getVideoOptions());
    L6:
        this(4, r2, r3, r4, r5, r0, r13.zza(), r13.getMediaAspectRatio(), 0, false, 0);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @NonNull
    public static com.google.android.gms.ads.nativead.NativeAdOptions zza(@Nullable zzbhk r5) {
        com.google.android.gms.ads.nativead.NativeAdOptions.Builder r0 = new com.google.android.gms.ads.nativead.NativeAdOptions.Builder();
        if (r5 == null) goto L5;
        int r1 = r5.zza;
        int r2 = 2;
        if (r1 != 2) goto L9;
    L23:
        r0.setAdChoicesPlacement(r5.zze);
    L24:
        r0.setReturnUrlsForImageAssets(r5.zzb);
        r0.setRequestMultipleImages(r5.zzd);
        return r0.build();
    L9:
        if (r1 != 3) goto L11;
    L20:
        com.google.android.gms.ads.internal.client.zzfk r3 = r5.zzf;
        if (r3 == null) goto L23;
        r0.setVideoOptions(new VideoOptions(r3));
        goto L23
    L11:
        if (r1 != 4) goto L24;
        r0.setRequestCustomMuteThisAd(r5.zzg);
        r0.setMediaAspectRatio(r5.zzh);
        r0.enableCustomClickGestureDirection(r5.zzi, r5.zzj);
        int r4 = r5.zzk;
        if (r4 != 0) goto L16;
    L15:
        r2 = 1;
    L19:
        r0.zzi(r2);
        goto L20
    L16:
        if (r4 != 2) goto L18;
        r2 = 3;
        goto L19
    L18:
        if (r4 != 1) goto L15;
    L5:
        return r0.build();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r0);
        SafeParcelWriter.writeBoolean(r5, 2, this.zzb);
        SafeParcelWriter.writeInt(r5, 3, this.zzc);
        SafeParcelWriter.writeBoolean(r5, 4, this.zzd);
        SafeParcelWriter.writeInt(r5, 5, this.zze);
        SafeParcelWriter.writeParcelable(r5, 6, this.zzf, r6, false);
        SafeParcelWriter.writeBoolean(r5, 7, this.zzg);
        SafeParcelWriter.writeInt(r5, 8, this.zzh);
        SafeParcelWriter.writeInt(r5, 9, this.zzi);
        SafeParcelWriter.writeBoolean(r5, 10, this.zzj);
        SafeParcelWriter.writeInt(r5, 11, this.zzk);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
