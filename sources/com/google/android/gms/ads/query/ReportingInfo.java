package com.google.android.gms.ads.query;

import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbwc;
import com.google.android.gms.internal.ads.zzbwd;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class ReportingInfo {
    private final zzbwd zza;

    @KeepForSdk
    public static final class Builder {
        private final zzbwc zza;

        @KeepForSdk
        public Builder(@NonNull View r2) {
            zzbwc r0 = new zzbwc();
            this.zza = r0;
            r0.zzb(r2);
        }

        static /* bridge */ /* synthetic */ zzbwc zza(Builder r0) {
            return r0.zza;
        }

        @NonNull
        @KeepForSdk
        public ReportingInfo build() {
            return new ReportingInfo(this, null);
        }

        @NonNull
        @KeepForSdk
        public Builder setAssetViews(@NonNull Map<String, View> r2) {
            this.zza.zzc(r2);
            return this;
        }
    }

    /* synthetic */ ReportingInfo(Builder r1, zzb r2) {
        this.zza = new zzbwd(Builder.zza(r1));
    }

    @KeepForSdk
    public void recordClick(@NonNull List<Uri> r2) {
        this.zza.zza(r2);
    }

    @KeepForSdk
    public void recordImpression(@NonNull List<Uri> r2) {
        this.zza.zzb(r2);
    }

    @KeepForSdk
    public void reportTouchEvent(@NonNull MotionEvent r2) {
        this.zza.zzc(r2);
    }

    @KeepForSdk
    public void updateClickUrl(@NonNull Uri r2, @NonNull UpdateClickUrlCallback r3) {
        this.zza.zzd(r2, r3);
    }

    @KeepForSdk
    public void updateImpressionUrls(@NonNull List<Uri> r2, @NonNull UpdateImpressionUrlsCallback r3) {
        this.zza.zze(r2, r3);
    }
}
