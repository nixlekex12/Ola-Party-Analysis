package com.google.android.gms.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.zzm;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class RequestConfiguration {

    @NonNull
    public static final List zza = null;
    private final int zzb;
    private final int zzc;

    @Nullable
    private final String zzd;
    private final List zze;
    private final PublisherPrivacyPersonalizationState zzf;

    public static class Builder {
        private int zza;
        private int zzb;

        @Nullable
        private String zzc;
        private final List zzd;
        private PublisherPrivacyPersonalizationState zze;

        public Builder() {
            this.zza = -1;
            this.zzb = -1;
            this.zzd = new ArrayList();
            this.zze = PublisherPrivacyPersonalizationState.DEFAULT;
        }

        @NonNull
        public RequestConfiguration build() {
            return new RequestConfiguration(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
        }

        @NonNull
        public Builder setMaxAdContentRating(@Nullable String r2) {
            if (r2 != null) goto L4;
        L16:
            r2 = null;
        L17:
            this.zzc = r2;
        L18:
            return this;
        L4:
            if ("".equals(r2) == true) goto L16;
            if ("G".equals(r2) == true) goto L17;
            if ("PG".equals(r2) == true) goto L17;
            if ("T".equals(r2) == true) goto L17;
            if ("MA".equals(r2) == true) goto L17;
            zzm.zzj("Invalid value passed to setMaxAdContentRating: ".concat(r2));
            goto L18
        }

        @NonNull
        public Builder setPublisherPrivacyPersonalizationState(@NonNull PublisherPrivacyPersonalizationState r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public Builder setTagForChildDirectedTreatment(int r3) {
            if (r3 == (-1)) goto L9;
            if (r3 == 0) goto L9;
            if (r3 == 1) goto L9;
            zzm.zzj("Invalid value passed to setTagForChildDirectedTreatment: " + r3);
        L10:
            return this;
        L9:
            this.zza = r3;
            goto L10
        }

        @NonNull
        public Builder setTagForUnderAgeOfConsent(int r3) {
            if (r3 == (-1)) goto L9;
            if (r3 == 0) goto L9;
            if (r3 == 1) goto L9;
            zzm.zzj("Invalid value passed to setTagForUnderAgeOfConsent: " + r3);
        L10:
            return this;
        L9:
            this.zzb = r3;
            goto L10
        }

        @NonNull
        public Builder setTestDeviceIds(@Nullable List<String> r2) {
            this.zzd.clear();
            if (r2 == null) goto L5;
            this.zzd.addAll(r2);
        L5:
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MaxAdContentRating {
    }

    public static final enum PublisherPrivacyPersonalizationState extends Enum<PublisherPrivacyPersonalizationState> {

        @NonNull
        public static final PublisherPrivacyPersonalizationState DEFAULT = null;

        @NonNull
        public static final PublisherPrivacyPersonalizationState DISABLED = null;

        @NonNull
        public static final PublisherPrivacyPersonalizationState ENABLED = null;
        private static final /* synthetic */ PublisherPrivacyPersonalizationState[] zza = null;
        private final int zzb;

        static {
            PublisherPrivacyPersonalizationState r0 = new PublisherPrivacyPersonalizationState("DEFAULT", 0, 0);
            DEFAULT = r0;
            PublisherPrivacyPersonalizationState r1 = new PublisherPrivacyPersonalizationState("ENABLED", 1, 1);
            ENABLED = r1;
            PublisherPrivacyPersonalizationState r3 = new PublisherPrivacyPersonalizationState("DISABLED", 2, 2);
            DISABLED = r3;
            zza = new PublisherPrivacyPersonalizationState[]{r0, r1, r3};
        }

        private PublisherPrivacyPersonalizationState(String r1, int r2, int r3) {
            super(r1, r2);
            this.zzb = r3;
        }

        @NonNull
        public static PublisherPrivacyPersonalizationState valueOf(@NonNull String r1) {
            return (PublisherPrivacyPersonalizationState) Enum.valueOf(PublisherPrivacyPersonalizationState.class, r1);
        }

        @NonNull
        public static PublisherPrivacyPersonalizationState[] values() {
            return (PublisherPrivacyPersonalizationState[]) zza.clone();
        }

        public int getValue() {
            return this.zzb;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TagForChildDirectedTreatment {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TagForUnderAgeOfConsent {
    }

    static {
        zza = Arrays.asList(new String[]{"MA", "T", "PG", "G"});
    }

    /* synthetic */ RequestConfiguration(int r1, int r2, String r3, List r4, PublisherPrivacyPersonalizationState r5, zzh r6) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
    }

    @NonNull
    public String getMaxAdContentRating() {
        String r0 = this.zzd;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NonNull
    public PublisherPrivacyPersonalizationState getPublisherPrivacyPersonalizationState() {
        return this.zzf;
    }

    public int getTagForChildDirectedTreatment() {
        return this.zzb;
    }

    public int getTagForUnderAgeOfConsent() {
        return this.zzc;
    }

    @NonNull
    public List<String> getTestDeviceIds() {
        return new ArrayList(this.zze);
    }

    @NonNull
    public Builder toBuilder() {
        Builder r0 = new Builder();
        r0.setTagForChildDirectedTreatment(this.zzb);
        r0.setTagForUnderAgeOfConsent(this.zzc);
        r0.setMaxAdContentRating(this.zzd);
        r0.setTestDeviceIds(this.zze);
        return r0;
    }
}
