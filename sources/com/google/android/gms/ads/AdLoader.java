package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.OnAdManagerAdViewLoadedListener;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbn;
import com.google.android.gms.ads.internal.client.zzbq;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzeu;
import com.google.android.gms.ads.internal.client.zzfk;
import com.google.android.gms.ads.internal.client.zzp;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbka;
import com.google.android.gms.internal.ads.zzbkc;
import com.google.android.gms.internal.ads.zzbkd;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbut;
import com.google.android.gms.internal.ads.zzbuv;

/* JADX INFO: loaded from: classes2.dex */
public class AdLoader {
    private final zzp zza;
    private final Context zzb;
    private final zzbn zzc;

    public static class Builder {
        private final Context zza;
        private final zzbq zzb;

        public Builder(@NonNull Context r4, @NonNull String r5) {
            Context r0 = (Context) Preconditions.checkNotNull(r4, "context cannot be null");
            zzbq r6 = zzay.zza().zzc(r4, r5, new zzbrb());
            this.zza = r0;
            this.zzb = r6;
        }

        @NonNull
        public AdLoader build() {
            return new AdLoader(this.zza, this.zzb.zze(), zzp.zza);
        L4:
            e = move-exception;
            zzm.zzh("Failed to build AdLoader.", e);
            zzeu r0 = new zzeu();
            return new AdLoader(this.zza, r0.zzc(), zzp.zza);
        }

        @NonNull
        public Builder forAdManagerAdView(@NonNull OnAdManagerAdViewLoadedListener r3, @NonNull AdSize... r4) {
            if (r4 == null) goto L11;
            if (r4.length <= 0) goto L11;
            zzq r0 = new zzq(this.zza, r4);     // Catch: RemoteException -> L7
            this.zzb.zzj(new zzbkc(r3), r0);     // Catch: RemoteException -> L7
        L9:
            return this;
        L7:
            e = move-exception;
            zzm.zzk("Failed to add Google Ad Manager banner ad listener", e);
        L11:
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }

        @NonNull
        public Builder forCustomFormatAd(@NonNull String r2, @NonNull NativeCustomFormatAd.OnCustomFormatAdLoadedListener r3, @Nullable NativeCustomFormatAd.OnCustomClickListener r4) {
            zzbut r0 = new zzbut(r3, r4);
            this.zzb.zzh(r2, r0.zzb(), r0.zza());     // Catch: RemoteException -> L5
        L7:
            return this;
        L5:
            e = move-exception;
            zzm.zzk("Failed to add custom format ad listener", e);
            goto L7
        }

        @NonNull
        public Builder forNativeAd(@NonNull NativeAd.OnNativeAdLoadedListener r3) {
            this.zzb.zzk(new zzbuv(r3));     // Catch: RemoteException -> L4
        L6:
            return this;
        L4:
            e = move-exception;
            zzm.zzk("Failed to add google native ad listener", e);
            goto L6
        }

        @NonNull
        public Builder withAdListener(@NonNull AdListener r3) {
            this.zzb.zzl(new com.google.android.gms.ads.internal.client.zzg(r3));     // Catch: RemoteException -> L4
        L6:
            return this;
        L4:
            e = move-exception;
            zzm.zzk("Failed to set AdListener.", e);
            goto L6
        }

        @NonNull
        public Builder withAdManagerAdViewOptions(@NonNull AdManagerAdViewOptions r2) {
            this.zzb.zzm(r2);     // Catch: RemoteException -> L4
        L6:
            return this;
        L4:
            e = move-exception;
            zzm.zzk("Failed to specify Ad Manager banner ad options", e);
            goto L6
        }

        @NonNull
        public Builder withNativeAdOptions(@NonNull NativeAdOptions r15) {
            zzbq r0 = this.zzb;     // Catch: RemoteException -> L8
            boolean r3 = r15.shouldReturnUrlsForImageAssets();     // Catch: RemoteException -> L8
            boolean r5 = r15.shouldRequestMultipleImages();     // Catch: RemoteException -> L8
            int r6 = r15.getAdChoicesPlacement();     // Catch: RemoteException -> L8
            if (r15.getVideoOptions() == null) goto L5;
            zzfk r1 = new zzfk(r15.getVideoOptions());     // Catch: RemoteException -> L8
        L6:
            r0.zzo(new zzbhk(4, r3, -1, r5, r6, r1, r15.zzc(), r15.getMediaAspectRatio(), r15.zza(), r15.zzb(), r15.zzd() - 1));     // Catch: RemoteException -> L8
        L10:
            return this;
        L5:
            r1 = null;
        L8:
            e = move-exception;
            zzm.zzk("Failed to specify native ad options", e);
            goto L10
        }

        @Deprecated
        public final Builder zza(String r2, com.google.android.gms.ads.formats.zzg r3, @Nullable com.google.android.gms.ads.formats.zzf r4) {
            zzbka r0 = new zzbka(r3, r4);
            this.zzb.zzh(r2, r0.zzd(), r0.zzc());     // Catch: RemoteException -> L5
        L7:
            return this;
        L5:
            e = move-exception;
            zzm.zzk("Failed to add custom template ad listener", e);
            goto L7
        }

        @Deprecated
        public final Builder zzb(com.google.android.gms.ads.formats.zzi r3) {
            this.zzb.zzk(new zzbkd(r3));     // Catch: RemoteException -> L4
        L6:
            return this;
        L4:
            e = move-exception;
            zzm.zzk("Failed to add google native ad listener", e);
            goto L6
        }

        @NonNull
        @Deprecated
        public final Builder zzc(@NonNull com.google.android.gms.ads.formats.NativeAdOptions r3) {
            this.zzb.zzo(new zzbhk(r3));     // Catch: RemoteException -> L4
        L6:
            return this;
        L4:
            e = move-exception;
            zzm.zzk("Failed to specify native ad options", e);
            goto L6
        }
    }

    AdLoader(Context r1, zzbn r2, zzp r3) {
        this.zzb = r1;
        this.zzc = r2;
        this.zza = r3;
    }

    private final void zzb(final zzdx r4) {
        zzbep.zza(this.zzb);
        if (((Boolean) zzbgi.zzc.zze()).booleanValue() == false) goto L14;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L14;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zza(this, r4));
        return;
    L14:
        this.zzc.zzg(this.zza.zza(this.zzb, r4));     // Catch: RemoteException -> L11
        return;
    L11:
        e = move-exception;
        zzm.zzh("Failed to load ad.", e);
    }

    public boolean isLoading() {
        return this.zzc.zzi();
    L4:
        e = move-exception;
        zzm.zzk("Failed to check if ad is loading.", e);
        return false;
    }

    @RequiresPermission
    public void loadAd(@NonNull AdRequest r1) {
        zzb(r1.zza);
    }

    public void loadAd(@NonNull AdManagerAdRequest r1) {
        zzb(r1.zza);
    }

    @RequiresPermission
    public void loadAds(@NonNull AdRequest r4, int r5) {
        zzdx r6 = r4.zza;
        this.zzc.zzh(this.zza.zza(this.zzb, r6), r5);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        zzm.zzh("Failed to load ads.", e);
    }

    final /* synthetic */ void zza(zzdx r4) {
        this.zzc.zzg(this.zza.zza(this.zzb, r4));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzm.zzh("Failed to load ad.", e);
    }
}
