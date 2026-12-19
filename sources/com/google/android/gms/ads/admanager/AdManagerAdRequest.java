package com.google.android.gms.ads.admanager;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.AdRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class AdManagerAdRequest extends AdRequest {

    public static final class Builder extends AbstractAdRequestBuilder<Builder> {
        public Builder() {
        }

        @NonNull
        public Builder addCategoryExclusion(@NonNull String r2) {
            this.zza.zzn(r2);
            return this;
        }

        @NonNull
        public Builder addCustomTargeting(@NonNull String r2, @NonNull String r3) {
            this.zza.zzp(r2, r3);
            return this;
        }

        @NonNull
        public Builder addCustomTargeting(@NonNull String r3, @NonNull List<String> r4) {
            if (r4 == null) goto L4;
            this.zza.zzp(r3, TextUtils.join(",", r4));
        L4:
            return this;
        }

        @NonNull
        public AdManagerAdRequest build() {
            return new AdManagerAdRequest(this, null);
        }

        @Override // com.google.android.gms.ads.AbstractAdRequestBuilder
        @NonNull
        public final /* bridge */ /* synthetic */ AbstractAdRequestBuilder self() {
            return this;
        }

        @Override // com.google.android.gms.ads.AbstractAdRequestBuilder
        @NonNull
        public Builder self() {
            return this;
        }

        @NonNull
        public Builder setPublisherProvidedId(@NonNull String r2) {
            this.zza.zzA(r2);
            return this;
        }
    }

    /* synthetic */ AdManagerAdRequest(Builder r1, zza r2) {
        super(r1);
    }

    @Override // com.google.android.gms.ads.AdRequest
    @NonNull
    public Bundle getCustomTargeting() {
        return this.zza.zze();
    }

    @NonNull
    public String getPublisherProvidedId() {
        return this.zza.zzl();
    }
}
