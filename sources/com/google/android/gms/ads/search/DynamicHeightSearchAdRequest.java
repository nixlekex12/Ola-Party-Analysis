package com.google.android.gms.ads.search;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.customevent.CustomEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class DynamicHeightSearchAdRequest {
    private final SearchAdRequest zza;

    public static final class Builder {
        private final zzb zza;
        private final Bundle zzb;

        public Builder() {
            this.zza = new zzb();
            this.zzb = new Bundle();
        }

        static /* bridge */ /* synthetic */ zzb zza(Builder r0) {
            return r0.zza;
        }

        @NonNull
        public Builder addCustomEventExtrasBundle(@NonNull Class<? extends CustomEvent> r2, @NonNull Bundle r3) {
            this.zza.zzb(r2, r3);
            return this;
        }

        @NonNull
        public Builder addNetworkExtras(@NonNull NetworkExtras r2) {
            this.zza.zzc(r2);
            return this;
        }

        @NonNull
        public Builder addNetworkExtrasBundle(@NonNull Class<? extends MediationAdapter> r2, @NonNull Bundle r3) {
            this.zza.zzd(r2, r3);
            return this;
        }

        @NonNull
        public DynamicHeightSearchAdRequest build() {
            this.zza.zzd(AdMobAdapter.class, this.zzb);
            return new DynamicHeightSearchAdRequest(this, null);
        }

        @NonNull
        public Builder setAdBorderSelectors(@NonNull String r3) {
            this.zzb.putString("csa_adBorderSelectors", r3);
            return this;
        }

        @NonNull
        public Builder setAdTest(boolean r3) {
            if (true == r3) goto L5;
            String r4 = "off";
        L6:
            this.zzb.putString("csa_adtest", r4);
            return this;
        L5:
            r4 = "on";
            goto L6
        }

        @NonNull
        public Builder setAdjustableLineHeight(int r3) {
            this.zzb.putString("csa_adjustableLineHeight", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setAdvancedOptionValue(@NonNull String r2, @NonNull String r3) {
            this.zzb.putString(r2, r3);
            return this;
        }

        @NonNull
        public Builder setAttributionSpacingBelow(int r3) {
            this.zzb.putString("csa_attributionSpacingBelow", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setBorderSelections(@NonNull String r3) {
            this.zzb.putString("csa_borderSelections", r3);
            return this;
        }

        @NonNull
        public Builder setChannel(@NonNull String r3) {
            this.zzb.putString("csa_channel", r3);
            return this;
        }

        @NonNull
        public Builder setColorAdBorder(@NonNull String r3) {
            this.zzb.putString("csa_colorAdBorder", r3);
            return this;
        }

        @NonNull
        public Builder setColorAdSeparator(@NonNull String r3) {
            this.zzb.putString("csa_colorAdSeparator", r3);
            return this;
        }

        @NonNull
        public Builder setColorAnnotation(@NonNull String r3) {
            this.zzb.putString("csa_colorAnnotation", r3);
            return this;
        }

        @NonNull
        public Builder setColorAttribution(@NonNull String r3) {
            this.zzb.putString("csa_colorAttribution", r3);
            return this;
        }

        @NonNull
        public Builder setColorBackground(@NonNull String r3) {
            this.zzb.putString("csa_colorBackground", r3);
            return this;
        }

        @NonNull
        public Builder setColorBorder(@NonNull String r3) {
            this.zzb.putString("csa_colorBorder", r3);
            return this;
        }

        @NonNull
        public Builder setColorDomainLink(@NonNull String r3) {
            this.zzb.putString("csa_colorDomainLink", r3);
            return this;
        }

        @NonNull
        public Builder setColorText(@NonNull String r3) {
            this.zzb.putString("csa_colorText", r3);
            return this;
        }

        @NonNull
        public Builder setColorTitleLink(@NonNull String r3) {
            this.zzb.putString("csa_colorTitleLink", r3);
            return this;
        }

        @NonNull
        public Builder setCssWidth(int r3) {
            this.zzb.putString("csa_width", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setDetailedAttribution(boolean r3) {
            this.zzb.putString("csa_detailedAttribution", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setFontFamily(@NonNull String r3) {
            this.zzb.putString("csa_fontFamily", r3);
            return this;
        }

        @NonNull
        public Builder setFontFamilyAttribution(@NonNull String r3) {
            this.zzb.putString("csa_fontFamilyAttribution", r3);
            return this;
        }

        @NonNull
        public Builder setFontSizeAnnotation(int r3) {
            this.zzb.putString("csa_fontSizeAnnotation", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setFontSizeAttribution(int r3) {
            this.zzb.putString("csa_fontSizeAttribution", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setFontSizeDescription(int r3) {
            this.zzb.putString("csa_fontSizeDescription", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setFontSizeDomainLink(int r3) {
            this.zzb.putString("csa_fontSizeDomainLink", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setFontSizeTitle(int r3) {
            this.zzb.putString("csa_fontSizeTitle", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setHostLanguage(@NonNull String r3) {
            this.zzb.putString("csa_hl", r3);
            return this;
        }

        @NonNull
        public Builder setIsClickToCallEnabled(boolean r3) {
            this.zzb.putString("csa_clickToCall", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsLocationEnabled(boolean r3) {
            this.zzb.putString("csa_location", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsPlusOnesEnabled(boolean r3) {
            this.zzb.putString("csa_plusOnes", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsSellerRatingsEnabled(boolean r3) {
            this.zzb.putString("csa_sellerRatings", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsSiteLinksEnabled(boolean r3) {
            this.zzb.putString("csa_siteLinks", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsTitleBold(boolean r3) {
            this.zzb.putString("csa_titleBold", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setIsTitleUnderlined(boolean r3) {
            this.zzb.putString("csa_noTitleUnderline", Boolean.toString(!r3));
            return this;
        }

        @NonNull
        public Builder setLocationColor(@NonNull String r3) {
            this.zzb.putString("csa_colorLocation", r3);
            return this;
        }

        @NonNull
        public Builder setLocationFontSize(int r3) {
            this.zzb.putString("csa_fontSizeLocation", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setLongerHeadlines(boolean r3) {
            this.zzb.putString("csa_longerHeadlines", Boolean.toString(r3));
            return this;
        }

        @NonNull
        public Builder setNumber(int r3) {
            this.zzb.putString("csa_number", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setPage(int r3) {
            this.zzb.putString("csa_adPage", Integer.toString(r3));
            return this;
        }

        @NonNull
        public Builder setQuery(@NonNull String r2) {
            this.zza.zze(r2);
            return this;
        }

        @NonNull
        public Builder setStyleId(@NonNull String r3) {
            this.zzb.putString("csa_styleId", r3);
            return this;
        }

        @NonNull
        public Builder setVerticalSpacing(int r3) {
            this.zzb.putString("csa_verticalSpacing", Integer.toString(r3));
            return this;
        }
    }

    /* synthetic */ DynamicHeightSearchAdRequest(Builder r2, zza r3) {
        this.zza = new SearchAdRequest(Builder.zza(r2), null);
    }

    @Nullable
    public <T extends CustomEvent> Bundle getCustomEventExtrasBundle(@NonNull Class<T> r2) {
        return this.zza.getCustomEventExtrasBundle(r2);
    }

    @Nullable
    public <T extends MediationAdapter> Bundle getNetworkExtrasBundle(@NonNull Class<T> r2) {
        return this.zza.getNetworkExtrasBundle(r2);
    }

    @NonNull
    public String getQuery() {
        return this.zza.getQuery();
    }

    public boolean isTestDevice(@NonNull Context r2) {
        return this.zza.isTestDevice(r2);
    }

    final zzdx zza() {
        return this.zza.zza();
    }
}
